package com.employee.controller;

import org.springframework.ui.Model;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.employee.dto.EmployeeDetailsDto;
import com.employee.entity.EmployeeDetails;
import com.employee.service.EmployeeService;

@Controller
public class EmployeeController
{
	@Autowired
	EmployeeService employeeService;
@RequestMapping("/registrationPage")
public String employeeRegistrationPage(Model model)
{
	model.addAttribute("employeeDetails", new EmployeeDetailsDto());
	return "EmployeeRegistration";
}

@RequestMapping("/registration")
public String employeeRegitration(EmployeeDetailsDto employeeDetailsDto )
{
	System.out.println(employeeDetailsDto);
	employeeService.employeeRegistration(employeeDetailsDto);
	return "redirect:/getAllEmployeeDetails";
}
@RequestMapping("/getAllEmployeeDetails")
public String getAllEmployeeDetails(Model model)
{
	List<EmployeeDetails> allEmployeeDetails=employeeService.getAllEmployeeDetails();
	model.addAttribute("allEmployeeDetails", allEmployeeDetails);
	return "DisplayAllEmployeeDetails";		
}
@RequestMapping("/deletebyid")
public String deleteEmployeeDetailsByUsingId(int empid)
{
	System.out.println(empid);
	employeeService.deleteEmployeeByUsingID(empid);
	return "redirect:/getAllEmployeeDetails";
}
@RequestMapping("/getbyusingid")
public void getEmployeeByUsingEmployeeId(int empid)
{
	EmployeeDetails employeeDetails=employeeService.getEmployeeBuUsingId(empid);
	System.out.println(employeeDetails);
}
@RequestMapping("/filterby")
public String filterEmployeeDetailsByUsingNameorEmailidorAddressorGender(String filter,Model model)
{
//	System.out.println(filter);
	List<EmployeeDetails> filterEmployeeDetails=employeeService.filterEmployeeDetails(filter);
	model.addAttribute("allEmployeeDetails",filterEmployeeDetails);
	return "DisplayAllEmployeeDetails";
}

}

