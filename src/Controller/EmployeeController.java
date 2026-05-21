/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Employee.EmployeeDAO;
import Model.Employee.Employee;
import Model.Employee.Table;
import View.Karyawan.ViewData;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Lab Informatika
 */

public class EmployeeController {
    ViewData view;
    
    EmployeeDAO employeeDao;
    
    List<Employee> employeeList;

    public EmployeeController(ViewData view) {
        this.view = view;
        this.employeeDao = new EmployeeDAO();
    }
    
    public void showAllEmployees(){
        employeeList = employeeDao.getAll();
        Table table = new Table(employeeList);
        view.getTable().setModel(table);
    }
    
    public void insertEmployee(){
        try {
            Employee tempEmployee = new Employee();
            
            String nama = view.getFieldNama();
            String divisi = view.getBoxDivisi();
            String status = "TETAP"; // default untuk karyawan dengan nilai akhir yang tidak mencukupi
            int nilai_target = view.getFieldNilaiTarget();            
            int nilai_disiplin = view.getFieldNilaiDisiplin();
            int nilai_inovasi = view.getFieldNilaiInovasi();
            
            // error handling
            if ("".equals(nama) || "".equals(divisi) || "".equals(nilai_target) || "".equals(nilai_disiplin) || "".equals(nilai_inovasi)){
                throw new Exception("Data tidak boleh kosong.");
            }
            // rumus nilai akhir = 50% target + 30% disiplin + 20% inovasi
            float nilai_akhir = (float) ((0.5f) * (float) nilai_target + (0.3f) * (float) nilai_disiplin + (0.2f) * (float) nilai_inovasi);
            
            // check status kelulusan
            if (
                ("Divisi Teknis".equals(divisi) && nilai_akhir > 80) ||
                ("Divisi Pemasaran".equals(divisi) && nilai_akhir > 85) 
               )
            {
                status = "PROMOSI";
            }
            
            tempEmployee.setNama(nama);
            tempEmployee.setDivisi(divisi);
            tempEmployee.setNilaiTarget(nilai_target);
            tempEmployee.setNilaiDisiplin(nilai_disiplin);
            tempEmployee.setNilaiInovasi(nilai_inovasi);
            tempEmployee.setNilaiAkhir(nilai_akhir);
            tempEmployee.setStatus(status);
            
            employeeDao.insert(tempEmployee);
            
            JOptionPane.showMessageDialog(null, "Employee baru berhasil ditambahkan.");
            
            showAllEmployees();
        } catch (Exception e) {
            System.out.println(e.getLocalizedMessage());
        }
    }
    
    public void editEmployee(int id){
        try {
            Employee tempEmployee = new Employee();
            
            String nama = view.getFieldNama();
            String divisi = view.getBoxDivisi();
            int nilai_target = view.getFieldNilaiTarget();            
            int nilai_disiplin = view.getFieldNilaiDisiplin();
            int nilai_inovasi = view.getFieldNilaiInovasi();
            String status = view.status;

            // error handling
            if ("".equals(nama) || "".equals(divisi) || "".equals(nilai_target) || "".equals(nilai_disiplin) || "".equals(nilai_inovasi)){
                throw new Exception("Data tidak boleh dikosong.");
            }
            
            tempEmployee.setId(id);
            tempEmployee.setNama(nama);
            tempEmployee.setDivisi(divisi);
            tempEmployee.setStatus(status);
            tempEmployee.setNilaiTarget(nilai_target);
            tempEmployee.setNilaiDisiplin(nilai_disiplin);
            tempEmployee.setNilaiInovasi(nilai_inovasi);
            
            employeeDao.update(tempEmployee);
            
            JOptionPane.showMessageDialog(null, "Berhasil mengubah data employee.");
            
            showAllEmployees();
        } catch (Exception e) {
            System.out.println(e.getLocalizedMessage());
        }
    }
    
    public void deleteEmployee(int baris){
        int id = (int) view.getTable().getValueAt(baris, 0);
        String nama = view.getTable().getValueAt(baris, 1).toString();
        // confirm dialog windows
        int input = JOptionPane.showConfirmDialog(null, "Apakah anda yakin ingin menghapus " + nama + "?", "Hapus Karyawan", JOptionPane.YES_NO_OPTION);
        
        if (input == 0) {
            employeeDao.delete(id);
            JOptionPane.showMessageDialog(null, "Berhasil menghapus karyawan.");
            showAllEmployees();
        }
    }
}
