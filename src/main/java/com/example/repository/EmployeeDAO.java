package com.example.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.model.Employee;
import com.example.config.DBConnection;

@Repository
public class EmployeeDAO {

	
	
	
    public static void addEmployee(Employee employee) throws SQLException, ClassNotFoundException {
        try {
           
            LocalDate birthDate = LocalDate.parse(employee.getDob());
            LocalDate currentDate = LocalDate.now();
            
            
            int age = Period.between(birthDate, currentDate).getYears();

            if (age < 18) {
                System.out.println("less than 18");
                return;
            }
        } catch (DateTimeParseException e) {
            System.out.println("where date.");
            return;
        }

        String sql = "INSERT INTO employee (name, dob, position, department_id) VALUES (?, ?, ?, ?)";
        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, employee.getName());
        ps.setString(2, employee.getDob());
        ps.setString(3, employee.getPosition());
        ps.setInt(4, employee.getDepartmentId());

        
        int row = ps.executeUpdate();
        if (row > 0) {
            System.out.println("Insert data Successful");
        } else {
            System.out.println("Insert Failed");
        }
        
        ps.close();
        con.close();
    }

    // GET ALL EMPLOYEES
    public static List<Employee> getEmployee() throws ClassNotFoundException, SQLException {
        List<Employee> employees = new ArrayList<Employee>();
        String sql = "select e.id, e.name, e.dob, e.position, e.department_id, d.name as department "
                + "from employee e left join department d on e.department_id = d.id";
        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Employee emp = new Employee();
            emp.setId(rs.getInt("id"));
            emp.setName(rs.getString("name"));
            emp.setDob(rs.getString("dob"));
            emp.setPosition(rs.getString("position"));
            emp.setDepartment(rs.getString("department"));
            employees.add(emp);
        }
        rs.close();
        ps.close();
        con.close();
        return employees;
    }

    // GET EMPLOYEE BY ID
    public static Employee getEmployeeById(int id) throws ClassNotFoundException, SQLException {
        String sql = "SELECT * FROM employee WHERE id=?";
        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Employee emp = null;
        if (rs.next()) {
            emp = new Employee();
            emp.setId(rs.getInt("id"));
            emp.setName(rs.getString("name"));
            emp.setDob(rs.getString("dob"));
            emp.setPosition(rs.getString("position"));
            emp.setDepartmentId(rs.getInt("department_id")); 
        }
        rs.close();
        ps.close();
        con.close();
        return emp;
    }

	
	
    
   
 // UPDATE EMPLOYEE
    public boolean updateEmployee(Employee emp) {
        String sql = "UPDATE employee SET name=?, dob=?, position=?, department_id=? WHERE id=?";
        try (Connection con = DBConnection.myConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, emp.getName());
            ps.setString(2, emp.getDob());
            ps.setString(3, emp.getPosition());
            ps.setInt(4, emp.getDepartmentId());
            ps.setInt(5, emp.getId());
            
            int row = ps.executeUpdate();
            if (row > 0) {
                System.out.println("Update Successful");
                return true;
            } else {
                System.out.println("Update Failed");
                return false;
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    
 // DELETE EMPLOYEE BY ID
    public static void deleteEmployee(int id) throws ClassNotFoundException, SQLException {
        String sql = "DELETE FROM employee WHERE id = ?";
        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);

        int row = ps.executeUpdate();
        if (row > 0) {
            System.out.println("Delete Successful");
        } else {
            System.out.println("Delete Failed");
        }
        ps.close();
        con.close();
    }
	
	
	
}
