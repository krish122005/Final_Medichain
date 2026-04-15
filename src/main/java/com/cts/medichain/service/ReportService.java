package com.cts.medichain.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.medichain.dto.ReportDTO;
import com.cts.medichain.entity.Report;
import com.cts.medichain.repository.ReportRepository;

import jakarta.transaction.Transactional;

@Service
public class ReportService {

    private final ReportRepository reportRepository;

    @Autowired
    public ReportService(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    public Report getReportById(Long id) {
        return reportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Report not found with id: " + id));
    }

    public List<ReportDTO> getAllReportsDTO() {
        return reportRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public String getFileName(Long id) {
        return getReportById(id).getFileName();
    }

    public void deleteReportById(Long id) {
        if (!reportRepository.existsById(id)) {
            throw new RuntimeException("Report not found: " + id);
        }
        reportRepository.deleteById(id);
    }

    @Transactional
    public void deleteReportByFileName(String fileName) {
        reportRepository.deleteByFileName(fileName);
    }

    private ReportDTO mapToDTO(Report report) {
        ReportDTO dto = new ReportDTO();
        dto.setReportId(report.getReportId());
        dto.setFileName(report.getFileName());
        dto.setScope(report.getScope());
        dto.setGeneratedBy(report.getGeneratedBy());
        dto.setGeneratedAt(report.getGeneratedAt());
        dto.setReportUri(report.getReportUri());
        dto.setParametersJSON(report.getParametersJSON());
        dto.setMetricsJSON(report.getMetricsJSON());
        return dto;
    }
}