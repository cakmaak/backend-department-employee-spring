package com.YusufZiya.Controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.YusufZiya.Controller.RestEmployeeController;
import com.YusufZiya.Dto.DtoDepartment;
import com.YusufZiya.Dto.DtoEmployee;
import com.YusufZiya.Service.IEmployeeService;



@RestController
@RequestMapping("rest/api/employee")
public  class RestEmployeeControllerimpl implements RestEmployeeController {
    
	
	@Autowired
	private IEmployeeService employeeService;

	
	
	
	@GetMapping("/list/{id}")
	@Override
	public DtoEmployee findEmployeeByid(@PathVariable(name = "id") Long id) {
		
		return employeeService.findEmployeeByid(id);
	}


	@PostMapping("/department/save")
	@Override
	public DtoDepartment saveDepartment(@RequestBody DtoDepartment newDepartment) {
		// TODO Auto-generated method stub
		return employeeService.saveDepartment(newDepartment);
	}
	
	
	@GetMapping("/department/list/{id}")
	@Override
	public DtoDepartment findDepartmenteByid(@PathVariable(name = "id")  Long id) {
		// TODO Auto-generated method stub
		return employeeService.findDepartmenteByid(id);
	}
	
	
	
	@PostMapping("empl/save/{depId}")
	@Override
	public DtoEmployee saveEmployee(@RequestBody DtoEmployee newEmployee,@PathVariable(name = "depId") Long depId) {
		
		
		return employeeService.saveEmployee(newEmployee, depId);
	}


}
