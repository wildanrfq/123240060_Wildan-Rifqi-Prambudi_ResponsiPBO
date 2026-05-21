/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Model.Employee;

import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public interface EmployeeInterface {
    public void insert(Employee employee);
    public void update(Employee employee);
    public void delete(int id);
    public List<Employee> getAll();
}
