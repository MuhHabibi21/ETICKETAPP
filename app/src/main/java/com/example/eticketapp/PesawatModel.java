package com.example.eticketapp;

public class PesawatModel {
    private int id;
    private String maskapai, asal, tujuan, tanggal, jam;
    private int harga;

    public PesawatModel(int id, String maskapai, String asal, String tujuan, String tanggal, String jam, int harga) {
        this.id = id;
        this.maskapai = maskapai;
        this.asal = asal;
        this.tujuan = tujuan;
        this.tanggal = tanggal;
        this.jam = jam;
        this.harga = harga;
    }

    public int getId() { return id; }
    public String getMaskapai() { return maskapai; }
    public String getAsal() { return asal; }
    public String getTujuan() { return tujuan; }
    public String getTanggal() { return tanggal; }
    public String getJam() { return jam; }
    public int getHarga() { return harga; }
}
