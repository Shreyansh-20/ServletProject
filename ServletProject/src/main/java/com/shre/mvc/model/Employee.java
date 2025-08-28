package com.shre.mvc.model;

public class Employee {

	private int empNo;
	private String empName;
	private Double empSalary;
	
	
	
	public void setEmpNo(int empNo)
	{
		this.empNo=empNo;
	}
	
	public void setEmpName(String empName)
	{
		this.empName=empName;
	}
	
	public void setEmpSalary(Double empSalary)
	{
		this.empSalary=empSalary;
	}
	
	
	public int getEmpNo()
	{
		return empNo;
	}
	
	public String getEmpName()
	{
		return empName;
	}
	
	public Double getEmpSalary()
	{
		return empSalary;
	}
}
