package com.cts.medichain.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cts.medichain.entity.KPI;


@Repository
public interface KPIRepository extends JpaRepository<KPI, Long> {
    List<KPI> findByCategory(String category);

}