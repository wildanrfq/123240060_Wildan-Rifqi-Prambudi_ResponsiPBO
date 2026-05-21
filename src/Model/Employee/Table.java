/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Employee;

import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Lab Informatika
 */
public class Table extends AbstractTableModel {
    List<Employee> employeeList;
    String[] columns = {"ID", "Divisi", "Nama", "Nilai Target", "Nilai Disiplin", "Nilai Inovasi", "Nilai Akhir", "Status"}; 

    public Table(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }

    @Override
    public int getRowCount() {
        return employeeList.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return switch (columnIndex) {
            case 0 -> employeeList.get(rowIndex).getId();
            case 1 -> employeeList.get(rowIndex).getDivisi();
            case 2 -> employeeList.get(rowIndex).getNama();
            case 3 -> employeeList.get(rowIndex).getNilaiTarget();
            case 4 -> employeeList.get(rowIndex).getNilaiDisiplin();
            case 5 -> employeeList.get(rowIndex).getNilaiInovasi();
            case 6 -> employeeList.get(rowIndex).getNilaiAkhir();
            case 7 -> employeeList.get(rowIndex).getStatus();
            default -> null;
        };
    };
    
    @Override
    public String getColumnName(int columnIndex){
        return columns[columnIndex];
    }
    
}
