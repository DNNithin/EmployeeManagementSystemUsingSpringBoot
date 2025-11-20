package com.employee.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
//@Getter
//@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDetailsDto 
{
private String empname;
private String empemailid;
private long mobilenumber;
private String gender;
private String address;
private double salary;
private int deptno;

}
