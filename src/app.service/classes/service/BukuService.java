/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import data.Buku;
import java.util.ArrayList;
import java.util.List;

public class BukuService {

    private List<Buku> daftarBuku = new ArrayList<>();

    public BukuService() {

        daftarBuku.add(new Buku("B001", "Pemrograman Java", 120000));
        daftarBuku.add(new Buku("B002", "Basis Data", 95000));
        daftarBuku.add(new Buku("B003", "Algoritma", 110000));
    }

    public void tampilkanBuku() {

        for (Buku b : daftarBuku) {
            System.out.println(b);
        }

    }
}