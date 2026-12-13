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

public class QueuePegawai {
    private NodePegawai front;
    private NodePegawai rear;
    private int jumlah;

    public QueuePegawai() {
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

    // Menambahkan data pegawai ke ujung belakang antrean (Rear)
    public void enqueue(Pegawai pegawai) {
        NodePegawai nodeBaru = new NodePegawai(pegawai);
        if (isEmpty()) {
            front = nodeBaru;
            rear = nodeBaru;
        } else {
            rear.setNext(nodeBaru);
            rear = nodeBaru;
        }
        jumlah++;
    }

    // Mengeluarkan data pegawai dari ujung depan antrean (Front)
    public Pegawai dequeue() {
        if (isEmpty()) {
            return null;
        }
        Pegawai dataKeluar = front.getData();
        front = front.getNext();
        if (front == null) {
            rear = null;
        }
        jumlah--;
        return dataKeluar;
    }

    // Melihat data pegawai paling depan tanpa menghapusnya
    public Pegawai peekFront() {
        if (isEmpty()) {
            return null;
        }
        return front.getData();
    }

    public Pegawai getPegawai(int index) {
        if (index < 0 || index >= jumlah) {
            return null;
        }
        NodePegawai bantu = front;
        for (int i = 0; i < index; i++) {
            bantu = bantu.getNext();
        }
        return bantu.getData();
    }

    public void inputDalam(Scanner input, int banyakTambah) {
        for (int i = 0; i < banyakTambah; i++) {
            System.out.println("\n===== ANTREAN PEGAWAI KE-" + (jumlah + 1) + " =====");
            Pegawai p = new Pegawai();
            p.inputData(input);
            enqueue(p);
        }
    }

    public int hitungGajiPokok(int gol) {
        switch (gol) {
            case 1: return 150000;
            case 2: return 200000;
            case 3: return 400000;
            case 4: return 500000;
            default: return 0;
        }
    }

    public int hitungTarifLembur(int gol) {
        switch (gol) {
            case 1: return 50000;
            case 2: return 75000;
            case 3: return 150000;
            case 4: return 200000;
            default: return 0;
        }
    }

    public int hitungJamLembur(Waktu lamaKerja) {
        int detikKerja = lamaKerja.keDetik();
        if (detikKerja < 8 * 3600) {
            return 0;
        }
        return (detikKerja - 8 * 3600) / 3600;
    }

    public int hitungTotalGaji(Pegawai pegawai) {
        Waktu kalkulator = new Waktu();
        Waktu lamaKerja = kalkulator.selisihReturn(pegawai.getDatang(), pegawai.getPulang());

        int gajiPokok = hitungGajiPokok(pegawai.getGol());
        int jamLembur = hitungJamLembur(lamaKerja);
        int gajiLembur = jamLembur * hitungTarifLembur(pegawai.getGol());

        return gajiPokok + gajiLembur;
    }

    public void tampilData() {
        System.out.println("\nDAFTAR ANTREAN GAJI HARIAN PT INFORMATIKA (FIFO - FRONT TO REAR)");
        String garis = "+-----+----------+--------------+--------------+------+------------+------------+--------------+--------------+------------+--------------+--------------+--------------+";

        System.out.println(garis);
        System.out.printf(
            "| %-3s | %-8s | %-12s | %-12s | %-4s | %-10s | %-10s | %-12s | %-12s | %-10s | %12s | %12s | %-12s |%n",
            "No", "NIP", "Nama", "Alamat", "Gol",
            "Datang", "Pulang", "Lama(Void)", "Lama(Return)",
            "Lembur", "Gaji Pokok", "Gaji Lembur", "Total Gaji"
        );
        System.out.println(garis);

        NodePegawai bantu = front;
        int no = 1;

        while (bantu != null) {
            Pegawai pegawai = bantu.getData();

            Waktu lamaVoid = new Waktu();
            lamaVoid.selisihVoid(pegawai.getDatang(), pegawai.getPulang());

            Waktu kalkulator = new Waktu();
            Waktu lamaReturn = kalkulator.selisihReturn(pegawai.getDatang(), pegawai.getPulang());

            int jamLembur = hitungJamLembur(lamaReturn);
            Waktu lamaLembur = new Waktu();
            lamaLembur.dariDetik(jamLembur * 3600);

            int gajiPokok = hitungGajiPokok(pegawai.getGol());
            int gajiLembur = jamLembur * hitungTarifLembur(pegawai.getGol());
            int totalGaji = gajiPokok + gajiLembur;

            System.out.printf(
                "| %-3d | %-8s | %-12s | %-12s | %-4d | %-10s | %-10s | %-12s | %-12s | %-10s | %,12d | %,12d | %,12d |%n",
                no++, pegawai.getNip(), pegawai.getNama(), pegawai.getAlamat(), pegawai.getGol(),
                pegawai.getDatang().tampilWaktu(), pegawai.getPulang().tampilWaktu(),
                lamaVoid.tampilWaktu(), lamaReturn.tampilWaktu(), lamaLembur.tampilWaktu(),
                gajiPokok, gajiLembur, totalGaji
            );

            bantu = bantu.getNext();
        }

        System.out.println(garis);
        System.out.printf("%nRata-rata Gaji : Rp%,.2f%n", hitungRataRata());
        System.out.printf("Gaji Tertinggi : Rp%,d%n", cariTertinggi());
        System.out.printf("Gaji Terendah  : Rp%,d%n", cariTerendah());
    }

    public double hitungRataRata() {
        if (isEmpty()) return 0;
        long total = 0;
        NodePegawai bantu = front;
        while (bantu != null) {
            total += hitungTotalGaji(bantu.getData());
            bantu = bantu.getNext();
        }
        return (double) total / jumlah;
    }

    public int cariTertinggi() {
        if (isEmpty()) return 0;
        int tertinggi = hitungTotalGaji(front.getData());
        NodePegawai bantu = front.getNext();
        while (bantu != null) {
            int total = hitungTotalGaji(bantu.getData());
            if (total > tertinggi) tertinggi = total;
            bantu = bantu.getNext();
        }
        return tertinggi;
    }

    public int cariTerendah() {
        if (isEmpty()) return 0;
        int terendah = hitungTotalGaji(front.getData());
        NodePegawai bantu = front.getNext();
        while (bantu != null) {
            int total = hitungTotalGaji(bantu.getData());
            if (total < terendah) terendah = total;
            bantu = bantu.getNext();
        }
        return terendah;
    }
}
