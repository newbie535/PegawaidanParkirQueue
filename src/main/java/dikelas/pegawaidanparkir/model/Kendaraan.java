/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dikelas.pegawaidanparkir.model;

/**
 *
 * @author Asus TUF
 */
public abstract class Kendaraan {
    private String platNomor;
    private Person pemilik;
    private int lamaParkir;
    private Waktu waktuMasuk;
    private Waktu waktuKeluar;
    

    public Kendaraan() {
        platNomor = "";
        pemilik = null;
        lamaParkir = 1;
    }

    public Kendaraan(String platNomor, Person pemilik, int lamaParkir) {
        this.platNomor = platNomor;
        this.pemilik = pemilik;
        this.lamaParkir = lamaParkir;
    }

    public String getPlatNomor() { return platNomor; }
    public void setPlatNomor(String platNomor) { this.platNomor = platNomor; }

    public Person getPemilik() { return pemilik; }
    public void setPemilik(Person pemilik) { this.pemilik = pemilik; }

    public int getLamaParkir() { return lamaParkir; }
    public void setLamaParkir(int lamaParkir) { this.lamaParkir = lamaParkir; }

    public void setWaktu(Waktu masuk, Waktu keluar) {
        this.waktuMasuk = masuk;
        this.waktuKeluar = keluar;
    }
    
    public Waktu getWaktuMasuk() { return waktuMasuk; }
    public Waktu getWaktuKeluar() { return waktuKeluar; }
    public abstract int hitungBiayaParkir();
    public abstract String getJenis();

    public String getStatusPemilik() {
        if (pemilik instanceof Pegawai) {
            return "Pegawai (" + pemilik.getNama() + ")";
        } else if (pemilik != null && !pemilik.getNama().equals("") && !pemilik.getNama().equals("-")) {
            return "Umum (" + pemilik.getNama() + ")";
        } else {
            return "Umum (Tanpa Identitas)";
        }
    }
}