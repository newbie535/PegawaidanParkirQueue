/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dikelas.pegawaidanparkir.model;

/**
 *
 * @author Asus TUF
 */

public class NodePegawai {
    private Pegawai data;
    private NodePegawai next;

    public NodePegawai(Pegawai data) {
        this.data = data;
        this.next = null;
    }

    public Pegawai getData() { return data; }
    public void setData(Pegawai data) { this.data = data; }

    public NodePegawai getNext() { return next; }
    public void setNext(NodePegawai next) { this.next = next; }
}
