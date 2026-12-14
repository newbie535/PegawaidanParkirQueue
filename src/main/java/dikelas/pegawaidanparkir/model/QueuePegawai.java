/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dikelas.pegawaidanparkir.model;

/**
 *
 * @author Asus TUF
 */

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
