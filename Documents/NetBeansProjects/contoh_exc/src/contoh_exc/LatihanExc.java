/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contoh_exc;

/**
 *
 * @author ThinkPad
 */
public class LatihanExc {
    public static void main(String[] args) {
        
            try {
            int bil = 10;
            System.out.println(bil /0);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Error Bos",
                    "Terjadi Kesalahan",
                    1);
        }
            System.out.println("Siapa");
        }
    }
    

