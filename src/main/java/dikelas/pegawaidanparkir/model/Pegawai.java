/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dikelas.pegawaidanparkir.model;

/**
 *
 * @author Asus TUF
 */
import java.util.Scanner;

public class Pegawai extends Person {
    private String nip;
    private int gol;
    private Waktu datang;
    private Waktu pulang;

    public Pegawai() {
        super();
        nip = "";
        gol = 1;
        datang = new Waktu();
        pulang = new Waktu();
    }

    public Pegawai(String nip, String nama, String alamat, int gol, Waktu datang, Waktu pulang) {
        super(nama, alamat);
        this.nip = nip;
        setGol(gol);
        this.datang = datang;
        this.pulang = pulang;
    }

    public void setNip(String nip) { this.nip = nip; }
    public void setGol(int gol) {
        if (gol >= 1 && gol <= 4) {
            this.gol = gol;
        }
    }
    public void setDatang(Waktu datang) { this.datang = datang; }
    public void setPulang(Waktu pulang) { this.pulang = pulang; }

    public String getNip() { return nip; }
    public int getGol() { return gol; }
    public Waktu getDatang() { return datang; }
    public Waktu getPulang() { return pulang; }

    public void inputData(Scanner input) {
        System.out.print("NIP    : ");
        setNip(input.nextLine());

        inputPerson(input);

        int pilihanGol;
        do {
            System.out.print("Golongan (1-4): ");
            pilihanGol = input.nextInt();
            input.nextLine();

            if (pilihanGol < 1 || pilihanGol > 4) {
                System.out.println("Golongan harus 1 sampai 4!");
            }
        } while (pilihanGol < 1 || pilihanGol > 4);

        setGol(pilihanGol);

        System.out.println("Waktu Datang:");
        datang.inputWaktu(input);

        System.out.println("Waktu Pulang:");
        pulang.inputWaktu(input);

        input.nextLine();
    }
}
