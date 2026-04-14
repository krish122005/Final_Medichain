package com.cts.medichain.ServiceImplementation;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cts.medichain.dto.AuditPackageDTO;
import com.cts.medichain.entity.AuditPackage;
import com.cts.medichain.entity.Report;
import com.cts.medichain.repository.AuditRepository;
import com.cts.medichain.repository.ReportRepository;
import com.cts.medichain.service.AuditPackageService;

@Service
public class AuditPackageServiceImplementation implements AuditPackageService {

    @Autowired private AuditRepository auditRepository;
    @Autowired private ReportRepository reportRepository;

    @Override
    @Transactional
    public AuditPackageDTO exportAuditPackage(LocalDateTime start, LocalDateTime end) {
        List<Report> reports = reportRepository.findByGeneratedAtBetween(start, end);
        if (reports.isEmpty()) throw new RuntimeException("No reports found for this period.");

        String dir = "C:/MediChain/Storage/Audits/";
        String path = dir + "Audit_Bundle_" + System.currentTimeMillis() + ".zip";

        try {
            Files.createDirectories(Paths.get(dir));
            try (ZipOutputStream zos = new ZipOutputStream(Files.newOutputStream(Paths.get(path)))) {
                for (Report r : reports) {
                    Path file = Paths.get(r.getReportUri());
                    if (Files.exists(file)) {
                        zos.putNextEntry(new ZipEntry(r.getReportId() + "_" + r.getFileName()));
                        Files.copy(file, zos);
                        zos.closeEntry();
                    }
                }
            }
            
            String checksum = calculateSHA256(path);
            AuditPackage ap = new AuditPackage();
            ap.setPeriodStart(start); ap.setPeriodEnd(end);
            ap.setPackageUri(path); ap.setChecksum(checksum);
            ap.setGeneratedAt(LocalDateTime.now());
            ap.setContentsJSON(reports.stream().map(r -> r.getReportId().toString()).collect(Collectors.toList()).toString());

            return mapToDTO(auditRepository.save(ap));
        } catch (Exception e) {
            throw new RuntimeException("Export failed: " + e.getMessage());
        }
    }

    @Override
    public byte[] getPackageFile(Long id) throws IOException {
        AuditPackage ap = auditRepository.findById(id).orElseThrow(() -> new RuntimeException("ID not found"));
        Path p = Paths.get(ap.getPackageUri());
        if (!Files.exists(p)) throw new IOException("File missing on disk");
        return Files.readAllBytes(p);
    }

    @Override
    public boolean verifyIntegrity(Long id) {
        try {
            AuditPackage ap = auditRepository.findById(id).orElseThrow();
            return calculateSHA256(ap.getPackageUri()).equalsIgnoreCase(ap.getChecksum());
        } catch (Exception e) { return false; }
    }

    private String calculateSHA256(String path) throws Exception {
        byte[] bytes = Files.readAllBytes(Paths.get(path));
        byte[] hash = MessageDigest.getInstance("SHA-256").digest(bytes);
        StringBuilder sb = new StringBuilder();
        for (byte b : hash) sb.append(String.format("%02x", b));
        return sb.toString();
    }

    @Override
    public List<AuditPackageDTO> getAllPackages() {
        return auditRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public AuditPackageDTO getPackageById(Long id) {
        return auditRepository.findById(id).map(this::mapToDTO).orElseThrow(() -> new RuntimeException("Not found"));
    }

    private AuditPackageDTO mapToDTO(AuditPackage ap) {
        AuditPackageDTO dto = new AuditPackageDTO();
        dto.setPackageId(ap.getPackageId());
        dto.setPeriodStart(ap.getPeriodStart());
        dto.setPeriodEnd(ap.getPeriodEnd());
        dto.setPackageUri(ap.getPackageUri());
        dto.setChecksum(ap.getChecksum());
        dto.setGeneratedAt(ap.getGeneratedAt());
        dto.setContentsJSON(ap.getContentsJSON());
        return dto;
    }
}