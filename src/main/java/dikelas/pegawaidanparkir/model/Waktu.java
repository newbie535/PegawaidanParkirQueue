/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dikelas.pegawaidanparkir.model;

/**
 *
 * @author Asus TUF
 */

public class Waktu {
    private int jam;
    private int menit;
    private int detik;

    public Waktu() {
        jam = 0;
        menit = 0;
        detik = 0;
    }

    public Waktu(int jam, int menit, int detik) {
        this.jam = jam;
        this.menit = menit;
        this.detik = detik;
    }

    public void setJam(int jam) { this.jam = jam; }
    public void setMenit(int menit) { this.menit = menit; }
    public void setDetik(int detik) { this.detik = detik; }

    public int getJam() { return jam; }
    public int getMenit() { return menit; }
    public int getDetik() { return detik; }

    public int keDetik() {
        return jam * 3600 + menit * 60 + detik;
    }

    public void dariDetik(int totalDetik) {
        jam = totalDetik / 3600;
        menit = (totalDetik % 3600) / 60;
        detik = totalDetik % 60;
    }

    public String tampilWaktu() {
        return String.format("%02d:%02d:%02d", jam, menit, detik);
    }

    public Waktu selisihReturn(Waktu awal, Waktu akhir) {
        int selisih = akhir.keDetik() - awal.keDetik();
        if (selisih < 0) {
            selisih += 24 * 3600;
        }
        Waktu hasil = new Waktu();
        hasil.dariDetik(selisih);
        return hasil;
    }

}