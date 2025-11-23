package com.khushi.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.khushi.entity.Employee;


    public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    }


