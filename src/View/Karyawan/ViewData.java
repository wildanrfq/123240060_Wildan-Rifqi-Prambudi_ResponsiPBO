//tambahin controller dan actionListener
package View.Karyawan;

import Controller.EmployeeController;
import Model.Employee.Employee;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import static java.awt.image.ImageObserver.ABORT;

public class ViewData extends JFrame {
    
    int baris;
    
    public JTable table;
    public JTextField fieldId, fieldNama, fieldNilaiTarget, fieldNilaiDisiplin, fieldNilaiInovasi;
    public JComboBox<String> boxDivisi;
    public JButton buttonAdd, buttonUpdate, buttonDelete, buttonClear;

    public ViewData(int baris, JTable table, JTextField fieldId, JTextField fieldNama, JTextField fieldNilaiTarget, JTextField fieldNilaiDisiplin, JTextField fieldNilaiInovasi, JComboBox<String> boxDivisi, JButton buttonAdd, JButton buttonUpdate, JButton buttonDelete, JButton buttonClear) throws HeadlessException {
        this.baris = baris;
        this.table = table;
        this.fieldId = fieldId;
        this.fieldNama = fieldNama;
        this.fieldNilaiTarget = fieldNilaiTarget;
        this.fieldNilaiDisiplin = fieldNilaiDisiplin;
        this.fieldNilaiInovasi = fieldNilaiInovasi;
        this.boxDivisi = boxDivisi;
        this.buttonAdd = buttonAdd;
        this.buttonUpdate = buttonUpdate;
        this.buttonDelete = buttonDelete;
        this.buttonClear = buttonClear;
    }
    public String status;
    public ViewData() {
        setTitle("Sistem Evaluasi Kinerja Karyawan");
        setSize(850, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 20, 550, 350);
        add(scrollPane);

        JLabel lNama = new JLabel("Nama Karyawan:");
        lNama.setBounds(600, 20, 150, 20);
        add(lNama);
        fieldNama = new JTextField();
        fieldNama.setBounds(600, 40, 200, 25);
        add(fieldNama);

        JLabel lDivisi = new JLabel("Divisi:");
        lDivisi.setBounds(600, 70, 150, 20);
        add(lDivisi);
        boxDivisi = new JComboBox<>(new String[]{"Divisi Teknis", "Divisi Pemasaran"});
        boxDivisi.setBounds(600, 90, 200, 25);
        add(boxDivisi);

        JLabel lTarget = new JLabel("Nilai Target:");
        lTarget.setBounds(600, 120, 150, 20);
        add(lTarget);
        fieldNilaiTarget = new JTextField();
        fieldNilaiTarget.setBounds(600, 140, 200, 25);
        add(fieldNilaiTarget);

        JLabel lDisiplin = new JLabel("Nilai Kedisiplinan:");
        lDisiplin.setBounds(600, 170, 150, 20);
        add(lDisiplin);
        fieldNilaiDisiplin = new JTextField();
        fieldNilaiDisiplin.setBounds(600, 190, 200, 25);
        add(fieldNilaiDisiplin);

        JLabel lInovasi = new JLabel("Nilai Inovasi:");
        lInovasi.setBounds(600, 220, 150, 20);
        add(lInovasi);
        fieldNilaiInovasi = new JTextField();
        fieldNilaiInovasi.setBounds(600, 240, 200, 25);
        add(fieldNilaiInovasi);

        buttonAdd = new JButton("Add");
        buttonAdd.setBounds(600, 280, 90, 25);
        add(buttonAdd);

        buttonUpdate = new JButton("Update");
        buttonUpdate.setBounds(710, 280, 90, 25);
        add(buttonUpdate);

        buttonDelete = new JButton("Delete");
        buttonDelete.setBounds(600, 315, 90, 25);
        add(buttonDelete);

        buttonClear = new JButton("Clear");
        buttonClear.setBounds(710, 315, 90, 25);
        add(buttonClear);

        fieldId = new JTextField(); // Hidden Field

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                fieldId.setText(table.getValueAt(row, 0).toString());
                fieldNama.setText(table.getValueAt(row, 1).toString());
                boxDivisi.setSelectedItem(table.getValueAt(row, 2).toString());
                fieldNilaiTarget.setText(table.getValueAt(row, 2).toString());
                fieldNilaiDisiplin.setText(table.getValueAt(row, 3).toString());
                fieldNilaiInovasi.setText(table.getValueAt(row, 4).toString());
                status = table.getValueAt(row, 5).toString();
            }
        });

        setVisible(true);
        
        EmployeeController controller = new EmployeeController(this);
        controller.showAllEmployees();
        
        table.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent e){
                super.mouseClicked(e);
                baris = table.getSelectedRow();
            }
        });
        
        // buttons action listener
        buttonAdd.addActionListener((ActionEvent e) -> {
            controller.insertEmployee();
        });
        
        buttonUpdate.addActionListener((ActionEvent e) -> {
            if (baris >= 0){
                int id = (int) table.getValueAt(baris, 0);
                controller.editEmployee(id);
            } else {
                JOptionPane.showMessageDialog(null, "Data belum dipilih.");
            }
        });
        
        buttonDelete.addActionListener((ActionEvent e) -> {
            if (baris >= 0){
                controller.deleteEmployee(baris);
            } else {
                JOptionPane.showMessageDialog(null, "Data belum dipilih.");
            }
        });
    }

    public int getFieldNilaiTarget() {
        String target = fieldNilaiTarget.getText();
        return Integer.parseInt(target);
    }

    public String getFieldNama() {
        return fieldNama.getText();
    }

    public int getFieldNilaiDisiplin() {
        String disiplin = fieldNilaiDisiplin.getText();
        return Integer.parseInt(disiplin);
    }

    public int getFieldNilaiInovasi() {
        String inovasi = fieldNilaiInovasi.getText();
        return Integer.parseInt(inovasi);
    }

    public String getBoxDivisi() {
        String divisi = boxDivisi.getSelectedItem().toString();
        return divisi;
    }

    public JTable getTable() {
        return table;
    }
}