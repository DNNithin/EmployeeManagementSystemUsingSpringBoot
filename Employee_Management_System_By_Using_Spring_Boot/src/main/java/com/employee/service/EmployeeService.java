package com.employee.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.dao.EmployeeDAO;
import com.employee.dto.EmployeeDetailsDto;
import com.employee.entity.EmployeeDetails;

/*@Repository is used to specify the class is used to write bussiness logic code to perform validation , calculations 
 * an also used to create the structure of response
 * and also used to create the bean for service classes. 
 */
@Service
public class EmployeeService 
{
@Autowired
private EmployeeDAO employeeDAO;
@Autowired
private ModelMapper mapper;
public void employeeRegistration (EmployeeDetailsDto employeeDetailsDto)
{
	EmployeeDetails employeeDetails=mapper.map(employeeDetailsDto, EmployeeDetails.class) ;
	
	employeeDAO.insertEmployeeDetails(employeeDetails);
	
}
public List<EmployeeDetails> getAllEmployeeDetails()
{
	return employeeDAO.getAllEmployeeDetails();
}
public void deleteEmployeeByUsingID(int empid)
{
	employeeDAO.deleteEmployeeDetailsByUsingId(empid);
}
public EmployeeDetails getEmployeeBuUsingId(int empid)
{
	return employeeDAO.getEmployeeDetailsByUsingPrimaryKey(empid);
}
public List<EmployeeDetails> filterEmployeeDetails(String filter)
{
	return employeeDAO.selectEmployeeDetailsByUsingEmployeeNameorEmailidOrGenderOrAddress(filter);
}
}
