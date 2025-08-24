package com.YusufZiya.Service.impl;

import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

import org.hibernate.engine.transaction.jta.platform.internal.SapNetWeaverJtaPlatform;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.YusufZiya.Dto.DtoDepartment;
import com.YusufZiya.Dto.DtoEmployee;
import com.YusufZiya.Exception.BaseException;
import com.YusufZiya.Exception.ErrorMessage;
import com.YusufZiya.Exception.MessageType;
import com.YusufZiya.Repository.DepartmentRepository;
import com.YusufZiya.Repository.EmployeeRepository;
import com.YusufZiya.Service.IEmployeeService;
import com.YusufZiya.model.Department;
import com.YusufZiya.model.Employee;

@Service
public class EmployeeServiceimpl implements IEmployeeService {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	
	@Autowired
	private DepartmentRepository departmentRepository;
	
	
	

	@Override
	public DtoEmployee findEmployeeByid(Long id) {
		
		DtoEmployee dtoEmployee =new DtoEmployee();
		DtoDepartment dtoDepartment=new DtoDepartment();
		
		Optional<Employee> optional=employeeRepository.findById(id);
		if (optional.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST,id.toString()));
			
		}
		Employee employee=optional.get();
		
		Department department=employee.getDepartment();
		
		BeanUtils.copyProperties(employee, dtoEmployee);
		
		BeanUtils.copyProperties(department, dtoDepartment);
		
		dtoEmployee.setDepartment(dtoDepartment);
		
		
		
		return dtoEmployee;
		

	}
	@Override
	public DtoEmployee saveEmployee(DtoEmployee newEmployee, Long depId) {
		
		DtoEmployee dtoEmployee =new DtoEmployee();
		Employee employee=new Employee();
		BeanUtils.copyProperties(newEmployee, employee);
		DtoDepartment dtoDepartment=findDepartmenteByid(depId);
		Department department=new Department();
		BeanUtils.copyProperties(dtoDepartment, department);
		employee.setDepartment(department);
		employeeRepository.save(employee);
		BeanUtils.copyProperties(employee, dtoEmployee);
		
		
		return dtoEmployee;
	}

		
		
		
		
		
		
		
	

	@Override
	public DtoDepartment saveDepartment(DtoDepartment newDepartment) {
		
		DtoDepartment dtoDepartment=new DtoDepartment();
		Department department=new Department();
		BeanUtils.copyProperties(newDepartment, department);
		departmentRepository.save(department);
		BeanUtils.copyProperties(department, dtoDepartment);
		return dtoDepartment;
	}

	@Override
	public DtoDepartment findDepartmenteByid(Long id) {
		DtoDepartment dtoDepartment=new DtoDepartment();
		Optional<Department> optional=departmentRepository.findById(id);
		Department department=optional.get();
		BeanUtils.copyProperties(department, dtoDepartment);
		
		return dtoDepartment;
		
		
		
		
		
		
		
		
		
		
		
	}

	

	

	

	
	

}
