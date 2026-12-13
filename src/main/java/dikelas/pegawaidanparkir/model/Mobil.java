/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dikelas.pegawaidanparkir.model;

/**
 *
 * @author Asus TUF
 */
public class Mobil extends Kendaraan {
    public Mobil() { super(); }
    public Mobil(String platNomor, Person pemilik, int lamaParkir) {
        super(platNomor, pemilik, lamaParkir);
    }

    @Override
    public String getJenis() { return "Mobil"; }

    @Override
    public int hitungBiayaParkir() {
        if (getPemilik() instanceof Pegawai) {
            return 6000;
        } else {
            return 3000 * getLamaParkir();
        }
    }
}
