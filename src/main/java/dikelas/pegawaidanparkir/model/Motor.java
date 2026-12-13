/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dikelas.pegawaidanparkir.model;

/**
 *
 * @author Asus TUF
 */
public class Motor extends Kendaraan {
    public Motor() { super(); }
    public Motor(String platNomor, Person pemilik, int lamaParkir) {
        super(platNomor, pemilik, lamaParkir);
    }

    @Override
    public String getJenis() { return "Motor"; }

    @Override
    public int hitungBiayaParkir() {
        if (getPemilik() instanceof Pegawai) {
            return 3000;
        } else {
            return 2000 * getLamaParkir();
        }
    }
}