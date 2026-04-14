package com.cts.medichain.service;

import java.util.List;

import com.cts.medichain.dto.KPIDTO;

public interface KPIService {
    List<KPIDTO> getAllKPIs();
    List<KPIDTO> getKPIsByCategory(String category);
    KPIDTO getKPIById(Long id);
    KPIDTO updateKPIMetric(Long id, KPIDTO kpiDTO);
}