package com.cts.medichain.service;

import java.time.LocalDateTime;
import java.util.List;
import com.cts.medichain.dto.AuditPackageDTO;

public interface AuditPackageService {

	List<AuditPackageDTO> getAllPackages();
	AuditPackageDTO getPackageById(Long id);
	byte[] getPackageFile(Long id) throws java.io.IOException;
	boolean verifyIntegrity(Long id);
	AuditPackageDTO exportAuditPackage(LocalDateTime start, LocalDateTime end);
}
