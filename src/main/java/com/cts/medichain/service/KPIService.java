package com.cts.medichain.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.medichain.dto.KPIDTO;
import com.cts.medichain.entity.KPI;
import com.cts.medichain.repository.KPIRepository;

@Service
public class  KPIService {

    private final KPIRepository kpiRepository;

    @Autowired
    public KPIService(KPIRepository kpiRepository) {
        this.kpiRepository = kpiRepository;
    }

    public List<KPIDTO> getAllKPIs() {
        return kpiRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<KPIDTO> getKPIsByCategory(String category) {
        return kpiRepository.findByCategory(category).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public KPIDTO getKPIById(Long id) {
        KPI kpi = kpiRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("KPI metric not found with id: " + id));
        return mapToDTO(kpi);
    }

    private KPIDTO mapToDTO(KPI kpi) {
        KPIDTO dto = new KPIDTO();
        dto.setKpiID(kpi.getKpiID());
        dto.setName(kpi.getName());
        dto.setDefinition(kpi.getDefinition());
        dto.setTarget(kpi.getTarget());
        dto.setCurrentValue(kpi.getCurrentValue());
        dto.setReportingPeriod(kpi.getReportingPeriod());
        dto.setCategory(kpi.getCategory());
        return dto;
    }
}