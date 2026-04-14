package com.cts.medichain.repository;
import com.cts.medichain.entity.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditRepository extends JpaRepository<AuditPackage,Long>{

	}
