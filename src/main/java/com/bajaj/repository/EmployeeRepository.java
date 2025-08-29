package com.bajaj.repository;

import com.bajaj.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    @Query("SELECT e.department, AVG(e.salary) FROM Employee e GROUP BY e.department HAVING AVG(e.salary) > (SELECT AVG(salary) FROM Employee)")
    List<Object[]> findDepartmentsWithAboveAverageSalary();
}
