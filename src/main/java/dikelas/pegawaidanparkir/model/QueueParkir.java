/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dikelas.pegawaidanparkir.model;

/**
 *
 * @author Asus TUF
 */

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

}