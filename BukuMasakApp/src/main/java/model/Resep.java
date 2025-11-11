package com.bukumasak.model;

import java.time.LocalDate;

/**
 * Model untuk menyimpan data resep masakan
 * Memiliki minimal 3 atribut sesuai requirement tugas
 */
public class Resep {
    private String namaResep;
    private String kategori;
    private String bahan;
    private String caraMasak;
    private int porsi;
    private LocalDate tanggalDibuat;
    
    // Constructor kosong
    public Resep() {
    }
    
    // Constructor dengan parameter
    public Resep(String namaResep, String kategori, String bahan, 
                 String caraMasak, int porsi, LocalDate tanggalDibuat) {
        this.namaResep = namaResep;
        this.kategori = kategori;
        this.bahan = bahan;
        this.caraMasak = caraMasak;
        this.porsi = porsi;
        this.tanggalDibuat = tanggalDibuat;
    }
    
    // Getter dan Setter untuk semua atribut
    public String getNamaResep() {
        return namaResep;
    }
    
    public void setNamaResep(String namaResep) {
        this.namaResep = namaResep;
    }
    
    public String getKategori() {
        return kategori;
    }
    
    public void setKategori(String kategori) {
        this.kategori = kategori;
    }
    
    public String getBahan() {
        return bahan;
    }
    
    public void setBahan(String bahan) {
        this.bahan = bahan;
    }
    
    public String getCaraMasak() {
        return caraMasak;
    }
    
    public void setCaraMasak(String caraMasak) {
        this.caraMasak = caraMasak;
    }
    
    public int getPorsi() {
        return porsi;
    }
    
    public void setPorsi(int porsi) {
        this.porsi = porsi;
    }
    
    public LocalDate getTanggalDibuat() {
        return tanggalDibuat;
    }
    
    public void setTanggalDibuat(LocalDate tanggalDibuat) {
        this.tanggalDibuat = tanggalDibuat;
    }
}