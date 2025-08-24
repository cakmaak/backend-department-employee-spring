package com.YusufZiya.Controller;

import com.YusufZiya.Dto.DtoDepartment;
import com.YusufZiya.Dto.DtoEmployee;

public interface RestEmployeeController {
	
	public DtoEmployee findEmployeeByid(Long id);
	public DtoEmployee saveEmployee(DtoEmployee newEmployee,Long depId);
	public DtoDepartment saveDepartment(DtoDepartment newDepartment);
	public DtoDepartment findDepartmenteByid(Long id);
	
	

}
