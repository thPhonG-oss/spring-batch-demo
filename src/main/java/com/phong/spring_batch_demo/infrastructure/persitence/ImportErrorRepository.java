package com.phong.spring_batch_demo.infrastructure.persitence;

import com.phong.spring_batch_demo.domain.entity.ImportError;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImportErrorRepository extends JpaRepository<ImportError, Long> {
}
