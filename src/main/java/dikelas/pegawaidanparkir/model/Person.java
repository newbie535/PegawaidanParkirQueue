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

public class Person {
    protected String nama;
    protected String alamat;

    public Person() {
        nama = "-";
        alamat = "-";
    }

    public Person(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
    }

    public void setNama(String nama) { this.nama = nama; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    public String getNama() { return nama; }
    public String getAlamat() { return alamat; }

    public void inputPerson(Scanner input) {
        System.out.print("Nama   : ");
        setNama(input.nextLine());

        System.out.print("Alamat : ");
        setAlamat(input.nextLine());
    }
}
