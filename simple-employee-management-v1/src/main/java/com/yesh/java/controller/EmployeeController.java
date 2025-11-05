package com.yesh.java.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.yesh.java.entity.Employee;
import com.yesh.java.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	@PostMapping("/save")
	public ResponseEntity<List<Employee>> addEmployee(@RequestBody Employee employee) {

		List<Employee> employeelist = employeeService.saveEmployee(employee);

		return ResponseEntity.ok(employeelist);

	}

	@GetMapping("/allEmployees")
	public ResponseEntity<List<Employee>> getAllEmployee() {

		List<Employee> employeelist = employeeService.getAllEmployees();

		return ResponseEntity.ok(employeelist);
	}

	@PutMapping("/updateEmployee/{EmpId}")
	public ResponseEntity<List<Employee>> updateEmployee(@PathVariable int EmpId, @RequestBody Employee employee) {

		List<Employee> employeelist = employeeService.updateEmployee(EmpId, employee);

		return ResponseEntity.ok(employeelist);
	}

	@DeleteMapping("/deleteEmployee/{EmpId}")
	public ResponseEntity<String> deleteEmployee(@PathVariable int EmpId) {

		return ResponseEntity.ok(employeeService.deleteEmployee(EmpId));
	}
}
