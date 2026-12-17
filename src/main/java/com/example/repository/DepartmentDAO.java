package com.example.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.model.Department;
import com.example.config.DBConnection;;
@Repository
public class DepartmentDAO {
	public static void addDepartment(Department dept) throws SQLException, ClassNotFoundException { // take dept class
		String sql = "INSERT INTO department (name, description) VALUES (?,?)";
		Connection conn = DBConnection.myConnection();
		PreparedStatement ps = conn.prepareStatement(sql);
		ps.setString(1, dept.getName()); // dept name
		ps.setString(2, dept.getDescription()); // dept desc

		int row = ps.executeUpdate(); // exec
		if (row > 0) {
			System.out.println("Department added successfully");
		} else {
			System.out.println("Failed");
		}

		ps.close();
		conn.close();
	} ///// add

	public static List<Department> getAllDepartments() throws ClassNotFoundException, SQLException {
		List<Department> departments = new ArrayList<Department>();
		String sql = "SELECT * FROM department";
		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();

		while (rs.next()) {
			Department dept = new Department();
			dept.setId(rs.getInt("id"));
			dept.setName(rs.getString("name"));
			dept.setDescription(rs.getString("description"));
			departments.add(dept);
		}
		rs.close();
		ps.close();
		con.close();
		return departments;
	} // end of get all departments
	
	
	
	
	
	
	
	  // DELETE DEPARTMENT
    public static void deleteDepartment(int id) throws ClassNotFoundException, SQLException {
        String sql = "DELETE FROM department WHERE id=?";
        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);

        int row = ps.executeUpdate();
        if (row > 0) {
            System.out.println("Department Delete Successful");
        } else {
            System.out.println("Department Delete Failed");
        }
        ps.close();
        con.close();
    } //END OF DELETE
	
	
	
    //Get department by id
    
    public static Department getDepartmentById(int id) throws ClassNotFoundException, SQLException {
        String sql = "SELECT * FROM department WHERE id=?";
        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        Department dept = null;
        if (rs.next()) {
            dept = new Department();
            dept.setId(rs.getInt("id"));
            dept.setName(rs.getString("name"));
            dept.setDescription(rs.getString("description"));
        }
        rs.close();
        ps.close();
        con.close();
        return dept;
    }
    
    
    
    
}
