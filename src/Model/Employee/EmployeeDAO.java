/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Employee;

import Model.DBConnection;
import java.sql.*;
import java.util.*;

/**
 *
 * @author Lab Informatika
 */
public class EmployeeDAO implements EmployeeInterface {

    @Override
    public void insert(Employee employee) {
        try {
            String query = "INSERT INTO evaluasi " + 
                    "(nama, divisi, nilai_target, nilai_disiplin, nilai_inovasi, nilai_akhir, status) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?);";
            
            PreparedStatement statement;
            statement = DBConnection.getConnection().prepareStatement(query);
            statement.setString(1, employee.getNama());            
            statement.setString(2, employee.getDivisi());
            statement.setFloat(3, employee.getNilaiTarget());
            statement.setFloat(4, employee.getNilaiDisiplin());
            statement.setFloat(5, employee.getNilaiInovasi());
            statement.setFloat(6, employee.getNilaiAkhir());
            statement.setString(7, employee.getStatus());
            
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println(e.getLocalizedMessage());
        }
    }

    @Override
    public void update(Employee employee) {
        try {
            String query = "UPDATE evaluasi " + 
                    "SET nama = ?, divisi = ?, nilai_target = ?, nilai_disiplin = ?, nilai_inovasi = ?, nilai_akhir = ?, status = ? " + 
                    "WHERE id = ?;";
            
            PreparedStatement statement;
            statement = DBConnection.getConnection().prepareStatement(query);
            statement.setString(1, employee.getNama());            
            statement.setString(2, employee.getDivisi());
            statement.setFloat(3, employee.getNilaiTarget());
            statement.setFloat(4, employee.getNilaiDisiplin());
            statement.setFloat(5, employee.getNilaiInovasi());
            statement.setFloat(6, employee.getNilaiAkhir());
            statement.setString(7, employee.getStatus());
            statement.setInt(8, employee.getId());
            
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println(e.getLocalizedMessage());
        }
    }

    @Override
    public void delete(int id) {
        try {
            String query = "DELETE FROM evaluasi WHERE id = ?;";
            PreparedStatement statement;
            statement = DBConnection.getConnection().prepareStatement(query);
            statement.setInt(1, id);
            
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println(e.getLocalizedMessage());
        }
    }

    @Override
    public List<Employee> getAll() {
        List<Employee> employeeList = null;
        try {
            employeeList = new ArrayList<>();
            try (Statement statement = DBConnection.getConnection().createStatement()) {
                String query = "SELECT * FROM evaluasi;";
                ResultSet rs = statement.executeQuery(query);
                while (rs.next()) {
                    Employee tempEmployee = new Employee();
                    tempEmployee.setId(rs.getInt("id"));
                    tempEmployee.setDivisi(rs.getString("divisi"));
                    tempEmployee.setNama(rs.getString("nama"));
                    tempEmployee.setNilaiTarget(rs.getInt("nilai_target"));
                    tempEmployee.setNilaiDisiplin(rs.getInt("nilai_disiplin"));
                    tempEmployee.setNilaiInovasi(rs.getInt("nilai_inovasi"));
                    tempEmployee.setNilaiAkhir(rs.getFloat("nilai_akhir"));
                    tempEmployee.setStatus(rs.getString("status"));
                    
                    employeeList.add(tempEmployee);
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getLocalizedMessage());
        }
        return employeeList;
    }
}
