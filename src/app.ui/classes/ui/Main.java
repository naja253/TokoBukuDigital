/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import service.BukuService;

public class Main {

    public static void main(String[] args) {

        BukuService service = new BukuService();

        System.out.println("=== SISTEM TOKO BUKU DIGITAL ===");

        service.tampilkanBuku();
    }
}