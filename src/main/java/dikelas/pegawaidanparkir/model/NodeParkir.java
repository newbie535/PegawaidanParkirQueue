/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dikelas.pegawaidanparkir.model;

/**
 *
 * @author Asus TUF
 */
public class NodeParkir {
    private Kendaraan data;
    private NodeParkir next;

    public NodeParkir(Kendaraan data) {
        this.data = data;
        this.next = null;
    }

    public Kendaraan getData() { return data; }
    public void setData(Kendaraan data) { this.data = data; }

    public NodeParkir getNext() { return next; }
    public void setNext(NodeParkir next) { this.next = next; }
}
