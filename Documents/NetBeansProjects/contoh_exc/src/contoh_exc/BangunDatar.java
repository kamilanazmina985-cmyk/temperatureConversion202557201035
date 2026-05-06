/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contoh_exc;

import javax.swing.JOptionPane;

/**
 *
 * @author ThinkPad
 */
public class BangunDatar {

    public static void main(String[] args) {
        BangunDatar Datar = new BangunDatar();

        String p = JOptionPane.showInputDialog("Masukkan Panjang Persegi : ");
        String l = JOptionPane.showInputDialog("Masukkan Lebar Persegi : ");

        double panjang = Double.parseDouble(p);
        double lebar = Double.parseDouble(l);
        double hasilPP = Datar.hitungLuasPP(panjang, lebar);
        JOptionPane.showMessageDialog(null, "Luas Persegi Panjang : " + hasilPP);

        String a = JOptionPane.showInputDialog("Masukkan Alas Segitiga : ");
        String t = JOptionPane.showInputDialog("Masukkan Tinggi Segitiga : ");

        double alas = Double.parseDouble(a);
        double tinggi = Double.parseDouble(t);
        double hasilLuasSegitiga = Datar.hitungLuasSegitiga(alas, tinggi);
        JOptionPane.showMessageDialog(null, "Volume Segitiga : " + hasilLuasSegitiga);

        String r = JOptionPane.showInputDialog("Luas Lingkaran");

        double jarijari = Double.parseDouble(r);
        double hasilLingkaran = Datar.hitungLuasLingkaran(jarijari);
        JOptionPane.showMessageDialog(null, "Luas Lingkaran : " + hasilLingkaran);
    }

    public double hitungLuasPP(double p, double l) {
        return p * l;
    }

    public double hitungLuasSegitiga(double a, double t) {
        return 0.5 * a * t;
    }

    public double hitungLuasLingkaran(double jarijari) {
        double phi = 3.14;
        return phi * jarijari * jarijari;
    }
}
