package com.YusufZiya.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.YusufZiya.model.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
