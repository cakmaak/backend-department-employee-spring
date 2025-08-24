package com.YusufZiya.Service;

import com.YusufZiya.Dto.DtoDepartment;
import com.YusufZiya.Dto.DtoEmployee;
import com.YusufZiya.model.Employee;

public interface IEmployeeService {
	
	public DtoEmployee findEmployeeByid(Long id);
	public DtoEmployee saveEmployee(DtoEmployee newEmployee,Long depId);
	public DtoDepartment saveDepartment(DtoDepartment newDepartment);
	public DtoDepartment findDepartmenteByid(Long id);
	
	
	

}
