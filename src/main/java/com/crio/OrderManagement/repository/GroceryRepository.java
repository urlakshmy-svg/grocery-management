package com.crio.OrderManagement.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.crio.OrderManagement.model.Grocery;

@Repository
public interface GroceryRepository extends JpaRepository<Grocery, Long> {
}

