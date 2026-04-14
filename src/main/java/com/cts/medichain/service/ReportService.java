package com.cts.medichain.service;

import java.io.IOException;
import java.util.List;

import com.cts.medichain.dto.ReportDTO;
import com.cts.medichain.entity.Report;


public interface ReportService {
    Report getReportById(Long id);
    List<ReportDTO> getAllReportsDTO();
    ReportDTO generateReport(String scope, String generatedBy);
    byte[] getReportFile(Long id) throws IOException;
    String getFileName(Long id);
    void deleteReportById(Long id);
    void deleteReportByFileName(String fileName);
}