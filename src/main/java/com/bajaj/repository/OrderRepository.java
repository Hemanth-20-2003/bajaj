package com.bajaj.repository;

import com.bajaj.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    @Query("SELECT o.customerName, SUM(o.quantity * o.price) as total FROM Order o WHERE o.orderDate BETWEEN ?1 AND ?2 GROUP BY o.customerName ORDER BY total DESC")
    List<Object[]> findCustomerTotalsByDateRange(LocalDate startDate, LocalDate endDate);
}
