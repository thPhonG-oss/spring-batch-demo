package com.phong.spring_batch_demo.infrastructure.persitence;

import com.phong.spring_batch_demo.domain.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
