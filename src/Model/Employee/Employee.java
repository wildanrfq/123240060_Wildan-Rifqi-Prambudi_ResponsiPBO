/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Employee;

/**
 *
 * @author Lab Informatika
 */
public class Employee {
    private int id;
    private float nilai_akhir, nilai_target, nilai_disiplin, nilai_inovasi;
    private String nama, divisi, status;

    public void setId(int id) {
        this.id = id;
    }

    public void setNilaiTarget(float nilai_target) {
        this.nilai_target = nilai_target;
    }

    public void setNilaiDisiplin(float nilai_disiplin) {
        this.nilai_disiplin = nilai_disiplin;
    }

    public void setNilaiInovasi(float nilai_inovasi) {
        this.nilai_inovasi = nilai_inovasi;
    }

    public void setNilaiAkhir(float nilai_akhir) {
        this.nilai_akhir = nilai_akhir;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setDivisi(String divisi) {
        this.divisi = divisi;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public float getNilaiTarget() {
        return nilai_target;
    }

    public float getNilaiDisiplin() {
        return nilai_disiplin;
    }

    public float getNilaiInovasi() {
        return nilai_inovasi;
    }

    public float getNilaiAkhir() {
        return nilai_akhir;
    }

    public String getNama() {
        return nama;
    }

    public String getDivisi() {
        return divisi;
    }

    public String getStatus() {
        return status;
    }
}
