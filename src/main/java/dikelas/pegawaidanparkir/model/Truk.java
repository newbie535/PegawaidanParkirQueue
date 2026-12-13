/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dikelas.pegawaidanparkir.model;

/**
 *
 * @author Asus TUF
 */
public class Truk extends Kendaraan {
    public Truk() { super(); }
    public Truk(String platNomor, Person pemilik, int lamaParkir) {
        super(platNomor, pemilik, lamaParkir);
    }

    @Override
    public String getJenis() { return "Truk"; }

    @Override
    public int hitungBiayaParkir() {
        return 5000 * getLamaParkir();
    }
}