/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehicles;

/**
 *
 * @author INFINIX
 */

class Segitiga {
    double alas = 10;
    double tinggi = 6;

    class HitungLuas {
        double hitung() {
            return (alas * tinggi) * 0.5;
        }
    }
}

public class LuasSegitigaMain {
    public static void main(String[] args) {
        Segitiga segitiga = new Segitiga();
        Segitiga.HitungLuas kalkulator = segitiga.new HitungLuas();
        double luas = kalkulator.hitung();

        System.out.println("Alas = " + segitiga.alas + ", Tinggi = " + segitiga.tinggi);
        System.out.println("Luas Segitiga = " + luas);
    }
}


