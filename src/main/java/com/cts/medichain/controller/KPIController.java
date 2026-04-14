package com.cts.medichain.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cts.medichain.dto.*;
import com.cts.medichain.service.KPIService;
@RestController
@RequestMapping("/api/kpis")
public class KPIController {

    @Autowired
    private KPIService kpiService;

    @GetMapping
    public List<KPIDTO> getAllKPIs() {
        return kpiService.getAllKPIs();
    }

    @GetMapping("/filter")
    public List<KPIDTO> getKPIsByCategory(@RequestParam String category) {
        return kpiService.getKPIsByCategory(category);
    }

    @GetMapping("/{id}")
    public KPIDTO getKPIById(@PathVariable Long id) {
        return kpiService.getKPIById(id); // If not found, throws RuntimeException caught by Global Handler
    }

    @PutMapping("/{id}")
    public KPIDTO updateKPI(@PathVariable Long id, @RequestBody KPIDTO kpiDTO) {
        return kpiService.updateKPIMetric(id, kpiDTO);
    }
}