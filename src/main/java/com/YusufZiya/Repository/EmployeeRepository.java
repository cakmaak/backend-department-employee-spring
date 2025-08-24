package com.YusufZiya.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.YusufZiya.model.Department;
import com.YusufZiya.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
