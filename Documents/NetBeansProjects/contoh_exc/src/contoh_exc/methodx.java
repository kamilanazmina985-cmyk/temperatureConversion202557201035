/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contoh_exc;

/**
 *
 * @author ThinkPad
 */
public class methodx {

    public double luas_lingkaran(int diameter) {
        double jari2 = diameter / 2;
        double luas = Math.PI * Math.pow(jari2, 2);
        return luas;
    }

    public double volume_tabung(int diameter, int tinggi) {
        double jari2 = diameter / 2;
        double volume = Math.PI * jari2 * jari2 * tinggi;
        return volume;
    }

    public double volume_kerucut(int diameter, int tinggi) {
        double jari2 = diameter / 2;
        double volume = (1.0 / 3) * Math.PI * jari2 * jari2 * tinggi;
        return volume;
    }

    public double volume_bola(int diameter, int tinggi) {
        double jari2 = diameter / 2;
        double volume = (4.0/3) * Math.PI * Math.pow(jari2, 3);
        return volume;
    }

    public static void main(String[] args) {
        methodx mt = new methodx();

        System.out.println(mt.luas_lingkaran(20));
        System.out.println(mt.volume_tabung(20, 10));
        System.out.println(mt.volume_kerucut(20, 10));
        System.out.println(mt.volume_bola(20, 10));
        System.exit(0);
    }

}
