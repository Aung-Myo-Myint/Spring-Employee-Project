package com.example.controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.model.Department;
import com.example.model.Employee;
import com.example.repository.DepartmentDAO;
import com.example.repository.EmployeeDAO;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

	
	public final EmployeeDAO employeeDao;
	public final DepartmentDAO departmentDao;
	
	public EmployeeController(EmployeeDAO employeeDao, DepartmentDAO departmentDao) {
		this.employeeDao = employeeDao;
		this.departmentDao =departmentDao;
	}
	
//	@GetMapping("/addEmployee")
//	public String addEmployeeForm(Model model) throws ClassNotFoundException, SQLException {
//		List<Department> departments = departmentDao.getAllDepartments();
//		model.addAttribute("departments",departments);
//		return "/addEmployee";
//	}
//	
//	
//	
//	@PostMapping("/addEmployee")
//	public String addEmployee(@RequestParam("name") String name,
//			@RequestParam("dob")String dob,
//			@RequestParam("position")String position,
//			@RequestParam("departmentId")int departmentId, Model model) throws ClassNotFoundException, SQLException {
//		Employee employee = new Employee();
//		employee.setName(name);
//		employee.setDob(dob);
//		employee.setPosition(position);
//		employee.setDepartmentId(departmentId);
//		EmployeeDAO.addEmployee(employee);
//		return "redirect/employees/list";
//	}


	
	
	@GetMapping("/addEmployee")
	public String addEmployeeForm(Model model) throws ClassNotFoundException, SQLException {
	    List<Department> departments = departmentDao.getAllDepartments();
	    model.addAttribute("departments", departments);
	    
	    
	    System.out.println("Department count: "+ departments.size());
	     for (Department dept : departments) {
			System.out.println(dept.getId()+" - "+dept.getName());
			
		}
	     return "addEmployee";
	}

	@PostMapping("/addEmployee")
	public String addEmployee(@RequestParam("name") String name,
	                          @RequestParam("dob") String dob,
	                          @RequestParam("position") String position,
	                          @RequestParam("departmentId") int departmentId) throws ClassNotFoundException, SQLException {
	    Employee employee = new Employee();
	    employee.setName(name);
	    employee.setDob(dob);
	    employee.setPosition(position);
	    employee.setDepartmentId(departmentId);
	    employeeDao.addEmployee(employee);
	    return "redirect:/employees/list";
	}

	
	@GetMapping("/list")
	public String list(Model model) throws ClassNotFoundException, SQLException {
	    List<Employee> employees = employeeDao.getEmployee();
	    model.addAttribute("employees", employees);
	    return "list";
	}
	 
	
//	@GetMapping("/update")
//	public String updateShowForm(@RequestParam("id") int id,
//			Model model) throws ClassNotFoundException, SQLException {
//		
//		Employee employee = (Employee) employeeDao.getEmployeeById(id);
//		model.addAttribute("employees",employee);
//		model.addAttribute("departments",departmentDao.getAllDepartments());
//		return "/edit";
//		
//		
//	}
//	
//	
//@PostMapping("/edit")
//public String edit(@RequestParam("name")String name,
//		@RequestParam("dob") String dob,
//		@RequestParam("position") String position,
//		@RequestParam("departmentId") int departmentId,
//		Model model) {
//	Employee emp = new Employee();
//	emp.setName(name);
//	emp.setDob(dob);
//	emp.setPosition(position);
//	emp.setDepartmentId(departmentId);
//	
//	boolean result = employeeDao.updateEmployee(emp);
//	if(result) {
//		System.out.println("Updated successful");
//	}
//	
//	return "redirect:/employees/list";
//}
	
	
	
	
	
	
	
	
	
	
	
	
	@GetMapping("/update")
	public String updateShowForm(@RequestParam("id") int id, Model model) throws ClassNotFoundException, SQLException {
	    Employee employee = employeeDao.getEmployeeById(id);
	    model.addAttribute("employees", employee);
	    model.addAttribute("departments", departmentDao.getAllDepartments());
	    return "edit";
	}

	@PostMapping("/edit")
	public String edit(@RequestParam("id") int id,
	                   @RequestParam("name") String name,
	                   @RequestParam("dob") String dob,
	                   @RequestParam("position") String position,
	                   @RequestParam("departmentId") int departmentId,
	                   Model model) {
	    Employee emp = new Employee();
	    emp.setId(id);
	    emp.setName(name);
	    emp.setDob(dob);
	    emp.setPosition(position);
	    emp.setDepartmentId(departmentId);

	    boolean result = employeeDao.updateEmployee(emp);
	    if (result) {
	        System.out.println("Update Successful");
	    } else {
	        System.out.println("Update Failed");
	    }
	    return "redirect:/employees/list";
	}

	
	
	@PostMapping("/delete")
	public String deleteEmployee(@RequestParam("id") int id) throws ClassNotFoundException, SQLException {
	    employeeDao.deleteEmployee(id);
	    return "redirect:/employees/list";
	}
}
