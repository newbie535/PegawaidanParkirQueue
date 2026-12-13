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

public class QueueParkir {
    private NodeParkir front;
    private NodeParkir rear;
    private int jumlah;

    public QueueParkir() {
        front = null;
        rear = null;
        jumlah = 0;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int getJumlah() {
        return jumlah;
    }

    // Menambahkan kendaraan ke ujung belakang antrean (Rear)
    public void enqueue(Kendaraan kendaraan) {
        NodeParkir nodeBaru = new NodeParkir(kendaraan);
        if (isEmpty()) {
            front = nodeBaru;
            rear = nodeBaru;
        } else {
            rear.setNext(nodeBaru);
            rear = nodeBaru;
        }
        jumlah++;
    }

    // Mengeluarkan kendaraan dari ujung depan antrean (Front)
    public Kendaraan dequeue() {
        if (isEmpty()) {
            return null;
        }
        Kendaraan dataKeluar = front.getData();
        front = front.getNext();
        if (front == null) {
            rear = null;
        }
        jumlah--;
        return dataKeluar;
    }

    // Melihat kendaraan terdepan tanpa menghapusnya
    public Kendaraan peekFront() {
        if (isEmpty()) {
            return null;
        }
        return front.getData();
    }

    public Kendaraan getKendaraan(int index) {
        if (index < 0 || index >= jumlah) {
            return null;
        }
        NodeParkir bantu = front;
        for (int i = 0; i < index; i++) {
            bantu = bantu.getNext();
        }
        return bantu.getData();
    }

    public void inputParkir(Scanner input, QueuePegawai daftarPegawai, int banyakTambah) {
        for (int i = 0; i < banyakTambah; i++) {
            System.out.println("\n===== ANTREAN KENDARAAN PARKIR KE-" + (jumlah + 1) + " =====");

            System.out.print("Plat Nomor : ");
            String plat = input.nextLine();

            int jenisChoice;
            do {
                System.out.println("Jenis Kendaraan:");
                System.out.println("1. Mobil");
                System.out.println("2. Motor");
                System.out.println("3. Truk");
                System.out.print("Pilih (1-3): ");
                jenisChoice = input.nextInt();
                input.nextLine();
            } while (jenisChoice < 1 || jenisChoice > 3);

            int statusChoice;
            do {
                System.out.println("Status Pemilik:");
                System.out.println("1. Pegawai (Pilih dari Data Pegawai)");
                System.out.println("2. Umum (Isi Identitas Baru)");
                System.out.println("3. Umum (Tanpa Identitas)");
                System.out.print("Pilih (1-3): ");
                statusChoice = input.nextInt();
                input.nextLine();
            } while (statusChoice < 1 || statusChoice > 3);

            Person pemilik = null;

            if (statusChoice == 1) {
                if (daftarPegawai == null || daftarPegawai.isEmpty()) {
                    System.out.println("Belum ada data pegawai di antrean! Dialihkan ke Umum (Tanpa Identitas).");
                    pemilik = new Person("-", "-");
                } else {
                    System.out.println("Pilih Pegawai:");
                    for (int p = 0; p < daftarPegawai.getJumlah(); p++) {
                        Pegawai pgw = daftarPegawai.getPegawai(p);
                        System.out.println((p + 1) + ". " + pgw.getNama() + " (NIP: " + pgw.getNip() + ")");
                    }
                    int idxPeg;
                    do {
                        System.out.print("Pilih pegawai (1-" + daftarPegawai.getJumlah() + "): ");
                        idxPeg = input.nextInt();
                        input.nextLine();
                    } while (idxPeg < 1 || idxPeg > daftarPegawai.getJumlah());

                    pemilik = daftarPegawai.getPegawai(idxPeg - 1);
                }
            } else if (statusChoice == 2) {
                Person pUmum = new Person();
                pUmum.inputPerson(input);
                pemilik = pUmum;
            } else {
                pemilik = new Person("-", "-");
            }

            int lamaParkir = 1;
            boolean isPegawai = (pemilik instanceof Pegawai);
            boolean isTruk = (jenisChoice == 3);

            if (!isPegawai || isTruk) {
                do {
                    System.out.print("Lama Parkir (Jam): ");
                    lamaParkir = input.nextInt();
                    input.nextLine();
                    if (lamaParkir <= 0) {
                        System.out.println("Lama parkir minimal 1 jam!");
                    }
                } while (lamaParkir <= 0);
            }

            Kendaraan k;
            if (jenisChoice == 1) {
                k = new Mobil(plat, pemilik, lamaParkir);
            } else if (jenisChoice == 2) {
                k = new Motor(plat, pemilik, lamaParkir);
            } else {
                k = new Truk(plat, pemilik, lamaParkir);
            }

            enqueue(k);
        }
    }

    public void tampilLaporanParkir() {
        System.out.println("\nLAPORAN ANTREAN BIAYA PARKIR KENDARAAN PT INFORMATIKA (FIFO - FRONT TO REAR)");
        String garis = "+-----+---------------+-----------------+----------------------------------+------------+------------------+";

        System.out.println(garis);
        System.out.printf("| %-3s | %-13s | %-15s | %-32s | %-10s | %16s |%n",
            "No", "Plat Nomor", "Jenis Kendaraan", "Status Pemilik", "Lama (Jam)", "Biaya Parkir (Rp)"
        );
        System.out.println(garis);

        int totalBiaya = 0;
        NodeParkir bantu = front;
        int no = 1;

        while (bantu != null) {
            Kendaraan k = bantu.getData();
            int biaya = k.hitungBiayaParkir();
            totalBiaya += biaya;

            String strLama = (k.getPemilik() instanceof Pegawai && !(k instanceof Truk))
                             ? "Flat(<=24h)"
                             : k.getLamaParkir() + " Jam";

            System.out.printf("| %-3d | %-13s | %-15s | %-32s | %-10s | %,16d |%n",
                no++, k.getPlatNomor(), k.getJenis(), k.getStatusPemilik(), strLama, biaya
            );

            bantu = bantu.getNext();
        }

        System.out.println(garis);
        System.out.printf("Total Pendapatan Parkir : Rp%,d%n", totalBiaya);
    }
}