package com.phong.spring_batch_demo.infrastructure.persitence;

import com.phong.spring_batch_demo.domain.entity.ImportJob;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImportJobRepository extends JpaRepository<ImportJob, Long> {
}
