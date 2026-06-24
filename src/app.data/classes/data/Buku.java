/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

public class Buku {

    private String kode;
    private String judul;
    private double harga;

    public Buku(String kode, String judul, double harga) {
        this.kode = kode;
        this.judul = judul;
        this.harga = harga;
    }

    public String getKode() {
        return kode;
    }

    public String getJudul() {
        return judul;
    }

    public double getHarga() {
        return harga;
    }

    @Override
    public String toString() {
        return "Kode: " + kode +
               ", Judul: " + judul +
               ", Harga: Rp" + harga;
    }
}