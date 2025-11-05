package com.yesh.java.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.yesh.java.entity.Employee;

@Service
public class EmployeeService {
	
	List<Employee> eachEmployee = new ArrayList<>();

	public List<Employee> saveEmployee(Employee employee) {
		eachEmployee.add(employee);
		return eachEmployee;

	}
	
	public List<Employee> getAllEmployees(){
		return eachEmployee;
	}
	
	
	public List<Employee> updateEmployee(int empId, Employee employee){
		
		for (Employee emp : eachEmployee) {
	        if (emp.getEmpId() == empId) {
	            emp.setEmpName(employee.getEmpName());
	            emp.setEmpDepartment(employee.getEmpDepartment());
	            emp.setEmpSalary(employee.getEmpSalary());
	            break;
	        }
	    }
	    return eachEmployee;
		
	}
	
	
	public String deleteEmployee(int empId) {
		
		boolean removed = false;

	    for (Employee emp : eachEmployee) {
	        if (emp.getEmpId() == empId) {
	            eachEmployee.remove(emp);
	            removed = true;
	            break;
	        }
	    }

	    if (removed) {
	        return "Employee with ID " + empId + " deleted successfully.";
	    } else {
	        return "Employee with ID " + empId + " not found.";
	    }
	}
}
