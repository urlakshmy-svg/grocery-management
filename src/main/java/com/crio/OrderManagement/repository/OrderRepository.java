package com.crio.OrderManagement.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.crio.OrderManagement.model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}

