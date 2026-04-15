package com.cts.medichain.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cts.medichain.dto.AuditPackageDTO;
import com.cts.medichain.service.AuditPackageService;


@RestController
@RequestMapping("/api/audit-packages")
public class AuditController {

    @Autowired
    private AuditPackageService auditService;

    @GetMapping
    public List<AuditPackageDTO> listAll() {
        return auditService.getAllPackages();
    }

    @GetMapping("/{id}")
    public AuditPackageDTO getDetail(@PathVariable Long id) {
        return auditService.getPackageById(id);
    }
}