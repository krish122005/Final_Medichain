package com.cts.medichain.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cts.medichain.dto.AuditPackageDTO;
import com.cts.medichain.entity.AuditPackage;
import com.cts.medichain.entity.Report;
import com.cts.medichain.repository.AuditRepository;
import com.cts.medichain.repository.ReportRepository;

@Service
public class AuditPackageService {

    @Autowired private AuditRepository auditRepository;
    @Autowired private ReportRepository reportRepository;
    

    public List<AuditPackageDTO> getAllPackages() {
        return auditRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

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