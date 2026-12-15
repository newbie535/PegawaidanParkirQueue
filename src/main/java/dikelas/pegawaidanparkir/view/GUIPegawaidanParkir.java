/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package dikelas.pegawaidanparkir.view;

import dikelas.pegawaidanparkir.model.*;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Asus TUF
 */
public class GUIPegawaidanParkir extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GUIPegawaidanParkir.class.getName());
    /**
     * Creates new form GUIPegawaidanParkir
     */
    
    private QueuePegawai queuePegawai = new QueuePegawai();
    private QueueParkir queueParkir = new QueueParkir();
    
    public GUIPegawaidanParkir() {
        initComponents();
        setLocationRelativeTo(null);
        inisialisasiCustom();
        refreshTabelPegawai();
        refreshTabelParkir();
    }
    
    private void inisialisasiCustom() {
        // Isi pilihan ComboBox
        ComboBoxGol.setModel(new DefaultComboBoxModel<>(new String[]{"1", "2", "3", "4"}));
        ComboBoxJenis.setModel(new DefaultComboBoxModel<>(new String[]{"Mobil", "Motor", "Truk"}));
        ComboBoxStatus.setModel(new DefaultComboBoxModel<>(new String[]{
            "Pegawai",
            "Umum (Dengan Identitas)",
            "Umum (Tanpa Identitas)"
        }));

        TextFieldJamMasuk.setText("");
        TextFieldMenitMasuk.setText("");
        TextFieldDetikMasuk.setText("");
        TextFieldJamPulang.setText("");
        TextFieldMenitPulang.setText("");
        TextFieldDetikPulang.setText("");

        TextFieldNamaUmum.setText("");
        TextFieldAlamatUmum.setText("");
        
        TextFieldJamMasukParkir.setText("");
        TextFieldMenitMasukParkir.setText("");
        TextFieldDetikMasukParkir.setText("");
        TextFieldJamPulangParkir.setText("");
        TextFieldMenitPulangParkir.setText("");
        TextFieldDetikPulangParkir.setText("");

        ButtonEnqueuePegawai.addActionListener(e -> aksiEnqueuePegawai());
        ButtonDequeuePegawai.addActionListener(e -> aksiDequeuePegawai());
        ButtonDummyConst.addActionListener(e -> aksiDummyConst());
        ButtonDummySet.addActionListener(e -> aksiDummySet());
        ButtonKeluar.addActionListener(e -> System.exit(0));
        ButtonEqueueParkir.addActionListener(e -> aksiEnqueueParkir());
        ButtonDequeueParkir.addActionListener(e -> aksiDequeueParkir());

        ComboBoxJenis.addActionListener(e -> aturStatusInputParkir());
        ComboBoxStatus.addActionListener(e -> aturStatusInputParkir());
        ComboBoxPegawai.addActionListener(e -> aturStatusInputParkir());

        aturStatusInputParkir();
    }

    private void aturStatusInputParkir() {
        int statusIdx = ComboBoxStatus.getSelectedIndex(); // 0: Pegawai, 1: Umum Nama, 2: Umum Tanpa Identitas

        ComboBoxPegawai.setEnabled(statusIdx == 0);
        TextFieldNamaUmum.setEnabled(statusIdx == 1);
        TextFieldAlamatUmum.setEnabled(statusIdx == 1);
        boolean perluWaktu = statusIdx != 0;
        TextFieldJamMasukParkir.setEnabled(perluWaktu);
        TextFieldMenitMasukParkir.setEnabled(perluWaktu);
        TextFieldDetikMasukParkir.setEnabled(perluWaktu);
        TextFieldJamPulangParkir.setEnabled(perluWaktu);
        TextFieldMenitPulangParkir.setEnabled(perluWaktu);
        TextFieldDetikPulangParkir.setEnabled(perluWaktu);

        // Pegawai: tampilkan jam dari tabel pegawai
        int idx = ComboBoxPegawai.getSelectedIndex();
        if (statusIdx == 0 && idx >= 0 && idx < queuePegawai.getJumlah()) {
            Pegawai p = queuePegawai.getPegawai(idx);
            TextFieldJamMasukParkir.setText(String.valueOf(p.getDatang().getJam()));
            TextFieldMenitMasukParkir.setText(String.valueOf(p.getDatang().getMenit()));
            TextFieldDetikMasukParkir.setText(String.valueOf(p.getDatang().getDetik()));
            TextFieldJamPulangParkir.setText(String.valueOf(p.getPulang().getJam()));
            TextFieldMenitPulangParkir.setText(String.valueOf(p.getPulang().getMenit()));
            TextFieldDetikPulangParkir.setText(String.valueOf(p.getPulang().getDetik()));
        }
    }

    private Waktu validasiWaktu(String jStr, String mStr, String dStr, String ket) throws Exception {
        int jam, menit, detik;
        try {
            jam = Integer.parseInt(jStr.trim());
            menit = Integer.parseInt(mStr.trim());
            detik = Integer.parseInt(dStr.trim());
        } catch (NumberFormatException e) {
            throw new Exception("Waktu " + ket + " (Jam, Menit, Detik) harus berupa angka bulat!");
        }

        if (jam < 0 || jam > 23) throw new Exception("Jam " + ket + " harus antara 0 - 23!");
        if (menit < 0 || menit > 59) throw new Exception("Menit " + ket + " harus antara 0 - 59!");
        if (detik < 0 || detik > 59) throw new Exception("Detik " + ket + " harus antara 0 - 59!");

        return new Waktu(jam, menit, detik);
    }
    
    private void aksiEnqueuePegawai() {
        try {
            String nama = TextFieldNama.getText().trim();
            String nip = TextFieldNIP.getText().trim();
            String alamat = TextFieldAlamat.getText().trim();

            if (nama.isEmpty() || nip.isEmpty() || alamat.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama, NIP, dan Alamat wajib diisi!", "Validasi Input", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (nama.matches(".*\\d.*")) {
                JOptionPane.showMessageDialog(this, "Nama tidak boleh mengandung angka!");
                return;
            }

            int gol = Integer.parseInt(ComboBoxGol.getSelectedItem().toString());
            Waktu datang = validasiWaktu(TextFieldJamMasuk.getText(), TextFieldMenitMasuk.getText(), TextFieldDetikMasuk.getText(), "Masuk");
            Waktu pulang = validasiWaktu(TextFieldJamPulang.getText(), TextFieldMenitPulang.getText(), TextFieldDetikPulang.getText(), "Pulang");

            Pegawai p = new Pegawai(nip, nama, alamat, gol, datang, pulang);
            queuePegawai.enqueue(p);

            TextFieldNama.setText("");
            TextFieldNIP.setText("");
            TextFieldAlamat.setText("");
            refreshTabelPegawai();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void aksiDequeuePegawai() {
        Pegawai keluar = queuePegawai.dequeue();
        if (keluar == null) {
            JOptionPane.showMessageDialog(this, "Antrean pegawai kosong, tidak ada data yang dapat di-dequeue.");
        } else {
            JOptionPane.showMessageDialog(this, "Pegawai paling depan berhasil dikeluarkan (Dequeue):\n"
                    + keluar.getNama() + " (NIP: " + keluar.getNip() + ")");
            refreshTabelPegawai();
        }
    }

    private void aksiDummyConst() {
        queuePegawai = new QueuePegawai();
        queuePegawai.enqueue(new Pegawai("001", "Udin", "disini", 3, new Waktu(8, 0, 0), new Waktu(17, 15, 10)));
        queuePegawai.enqueue(new Pegawai("002", "Budi", "disana", 2, new Waktu(8, 0, 0), new Waktu(18, 0, 0)));
        queuePegawai.enqueue(new Pegawai("003", "Eka", "dimana", 4, new Waktu(7, 30, 0), new Waktu(16, 30, 0)));
        refreshTabelPegawai();
        JOptionPane.showMessageDialog(this, "Data pegawai via Constructor berhasil di-enqueue!");
    }

    private void aksiDummySet() {
        queuePegawai = new QueuePegawai();

        Pegawai p1 = new Pegawai();
        p1.setNip("004");
        p1.setNama("Ani");
        p1.setAlamat("situ");
        p1.setGol(1);
        p1.setDatang(new Waktu(8, 0, 0));
        p1.setPulang(new Waktu(17, 0, 0));
        queuePegawai.enqueue(p1);

        Pegawai p2 = new Pegawai();
        p2.setNip("005");
        p2.setNama("Tejo");
        p2.setAlamat("kemana");
        p2.setGol(3);
        p2.setDatang(new Waktu(8, 0, 0));
        p2.setPulang(new Waktu(18, 0, 0));
        queuePegawai.enqueue(p2);

        refreshTabelPegawai();
        JOptionPane.showMessageDialog(this, "Data pegawai via Setter berhasil di-enqueue!");
    }

    private void refreshTabelPegawai() {
        String[] kolom = {
            "No", "NIP", "Nama", "Gol", "Jam Masuk", "Jam Pulang",
            "Alamat", "Lama", "Lembur", "Gaji Pokok", "Gaji Lembur", "Total Gaji"
        };

        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        ComboBoxPegawai.removeAllItems();

        for (int i = 0; i < queuePegawai.getJumlah(); i++) {
            Pegawai p = queuePegawai.getPegawai(i);

            Waktu kalkulator = new Waktu();
            Waktu lamaKerja = kalkulator.selisihReturn(p.getDatang(), p.getPulang());

            int jamLembur = queuePegawai.hitungJamLembur(lamaKerja);
            Waktu lamaLembur = new Waktu();
            lamaLembur.dariDetik(jamLembur * 3600);

            int gajiPokok = queuePegawai.hitungGajiPokok(p.getGol());
            int gajiLembur = jamLembur * queuePegawai.hitungTarifLembur(p.getGol());
            int totalGaji = gajiPokok + gajiLembur;

            model.addRow(new Object[]{
                (i + 1),
                p.getNip(),
                p.getNama(),
                p.getGol(),
                p.getDatang().tampilWaktu(),
                p.getPulang().tampilWaktu(),
                p.getAlamat(),
                lamaKerja.tampilWaktu(),
                lamaLembur.tampilWaktu(),
                String.format("Rp%,d", gajiPokok),
                String.format("Rp%,d", gajiLembur),
                String.format("Rp%,d", totalGaji)
            });

            ComboBoxPegawai.addItem(p.getNama() + " (NIP: " + p.getNip() + ")");
        }

        TablePegawai.setModel(model);
        if (TablePegawai.getColumnModel().getColumnCount() > 0) {
            TablePegawai.getColumnModel().getColumn(0).setPreferredWidth(30);
            TablePegawai.getColumnModel().getColumn(1).setPreferredWidth(50);
            TablePegawai.getColumnModel().getColumn(3).setPreferredWidth(30);
        }

        LabelRata.setText(String.format("Rata-Rata Gaji : Rp%,.2f", queuePegawai.hitungRataRata()));
        LabelTerendah.setText(String.format("Gaji Terendah  : Rp%,d", queuePegawai.cariTerendah()));
        LabelTertinggi.setText(String.format("Gaji Tertinggi : Rp%,d", queuePegawai.cariTertinggi()));
    }

    // ==================== LOGIKA TAB 2: PARKIR ====================
    private void aksiEnqueueParkir() {
        String plat = TextFieldPlat.getText().trim();
        if (plat.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Plat Kendaraan wajib diisi!", "Validasi Input", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String jenis = ComboBoxJenis.getSelectedItem().toString();
        int statusIdx = ComboBoxStatus.getSelectedIndex();
        Person pemilik;

        if (statusIdx == 0) {
            if (queuePegawai.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Belum ada data pegawai! Isi dulu di tab Gaji Pegawai.");
                return;
            } else {
                pemilik = queuePegawai.getPegawai(ComboBoxPegawai.getSelectedIndex());
            }
        } else if (statusIdx == 1) { // Umum dengan Identitas
            String namaUmum = TextFieldNamaUmum.getText().trim();
            String alamatUmum = TextFieldAlamatUmum.getText().trim();
            if (namaUmum.isEmpty() || alamatUmum.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama Umum dan Alamat Umum wajib diisi!", "Validasi Input", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (namaUmum.matches(".*\\d.*")) {
                JOptionPane.showMessageDialog(this, "Nama tidak boleh mengandung angka!");
                return;
            }
            pemilik = new Person(namaUmum, alamatUmum);
        } else { // Umum tanpa Identitas
            pemilik = new Person("-", "-");
        }

        int lamaParkir = 1;
        Waktu masuk = null;
        Waktu keluar = null;
        boolean isPegawai = (pemilik instanceof Pegawai);

        if (isPegawai) {
            Pegawai p = (Pegawai) pemilik;
            masuk = p.getDatang();
            keluar = p.getPulang();
        } else {
            try {
                masuk = validasiWaktu(TextFieldJamMasukParkir.getText(), TextFieldMenitMasukParkir.getText(), TextFieldDetikMasukParkir.getText(), "Masuk");
                keluar = validasiWaktu(TextFieldJamPulangParkir.getText(), TextFieldMenitPulangParkir.getText(), TextFieldDetikPulangParkir.getText(), "Keluar");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e.getMessage(), "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        Waktu durasi = new Waktu().selisihReturn(masuk, keluar);
        lamaParkir = Math.max(1, (durasi.keDetik() + 3599) / 3600);

        Kendaraan k;
        if (jenis.equals("Mobil")) k = new Mobil(plat, pemilik, lamaParkir);
        else if (jenis.equals("Motor")) k = new Motor(plat, pemilik, lamaParkir);
        else k = new Truk(plat, pemilik, lamaParkir);

        k.setWaktu(masuk, keluar);
        queueParkir.enqueue(k);
        TextFieldPlat.setText("");
        TextFieldNamaUmum.setText("");
        TextFieldAlamatUmum.setText("");
        refreshTabelParkir();
    }

    private void aksiDequeueParkir() {
        Kendaraan keluar = queueParkir.dequeue();
        if (keluar == null) {
            JOptionPane.showMessageDialog(this, "Antrean parkir kosong, tidak ada kendaraan yang keluar.");
        } else {
            JOptionPane.showMessageDialog(this, String.format(
                    "Kendaraan paling depan keluar dari antrean parkir (Dequeue):\n%s - %s\nBiaya: Rp%,d",
                    keluar.getJenis(), keluar.getPlatNomor(), keluar.hitungBiayaParkir()));
            refreshTabelParkir();
        }
    }

    private void refreshTabelParkir() {
        String[] kolom = {
            "No", "Plat", "Jenis Kendaraan", "Status pemilik", "Masuk", "Keluar", "Lama", "Biaya Parkir"
        };

        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };


        for (int i = 0; i < queueParkir.getJumlah(); i++) {
            Kendaraan k = queueParkir.getKendaraan(i);
            int biaya = k.hitungBiayaParkir();

            String strLama = k.getLamaParkir() + " Jam";

            model.addRow(new Object[]{
                (i + 1),
                k.getPlatNomor(),
                k.getJenis(),
                k.getStatusPemilik(),
                k.getWaktuMasuk() == null ? "-" : k.getWaktuMasuk().tampilWaktu(),
                k.getWaktuKeluar() == null ? "-" : k.getWaktuKeluar().tampilWaktu(),
                strLama,
                String.format("Rp%,d", biaya)
            });
        }

        TableParkir.setModel(model);
        if (TableParkir.getColumnModel().getColumnCount() > 0) {
            TableParkir.getColumnModel().getColumn(0).setPreferredWidth(30);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jRadioButtonMenuItem1 = new javax.swing.JRadioButtonMenuItem();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        TextFieldNama = new javax.swing.JTextField();
        TextFieldNIP = new javax.swing.JTextField();
        TextFieldAlamat = new javax.swing.JTextField();
        TextFieldJamMasuk = new javax.swing.JTextField();
        TextFieldMenitMasuk = new javax.swing.JTextField();
        TextFieldDetikMasuk = new javax.swing.JTextField();
        TextFieldJamPulang = new javax.swing.JTextField();
        TextFieldMenitPulang = new javax.swing.JTextField();
        TextFieldDetikPulang = new javax.swing.JTextField();
        ComboBoxGol = new javax.swing.JComboBox<>();
        ButtonEnqueuePegawai = new javax.swing.JButton();
        ButtonDequeuePegawai = new javax.swing.JButton();
        ButtonDummyConst = new javax.swing.JButton();
        ButtonDummySet = new javax.swing.JButton();
        LabelJudulTabel = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablePegawai = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        LabelRata = new javax.swing.JLabel();
        LabelTerendah = new javax.swing.JLabel();
        LabelTertinggi = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        TextFieldPlat = new javax.swing.JTextField();
        ComboBoxJenis = new javax.swing.JComboBox<>();
        ButtonEqueueParkir = new javax.swing.JButton();
        ButtonDequeueParkir = new javax.swing.JButton();
        LabelJudulParkir = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        TableParkir = new javax.swing.JTable();
        jLabel13 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        ComboBoxStatus = new javax.swing.JComboBox<>();
        jLabel14 = new javax.swing.JLabel();
        ComboBoxPegawai = new javax.swing.JComboBox<>();
        jLabel15 = new javax.swing.JLabel();
        TextFieldNamaUmum = new javax.swing.JTextField();
        TextFieldAlamatUmum = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        TextFieldJamMasukParkir = new javax.swing.JTextField();
        TextFieldMenitMasukParkir = new javax.swing.JTextField();
        TextFieldDetikMasukParkir = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        TextFieldJamPulangParkir = new javax.swing.JTextField();
        TextFieldMenitPulangParkir = new javax.swing.JTextField();
        TextFieldDetikPulangParkir = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        LabelJudul = new javax.swing.JLabel();
        ButtonKeluar = new javax.swing.JButton();

        jRadioButtonMenuItem1.setSelected(true);
        jRadioButtonMenuItem1.setText("jRadioButtonMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 51, 51));

        TextFieldNama.addActionListener(this::TextFieldNamaActionPerformed);

        TextFieldNIP.addActionListener(this::TextFieldNIPActionPerformed);

        TextFieldAlamat.addActionListener(this::TextFieldAlamatActionPerformed);

        TextFieldJamMasuk.setText("Jam");

        TextFieldMenitMasuk.setText("Menit");

        TextFieldDetikMasuk.setText("Detik");

        TextFieldJamPulang.setText("Jam");

        TextFieldMenitPulang.setText("Menit");

        TextFieldDetikPulang.setText("Detik");

        ComboBoxGol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        ButtonEnqueuePegawai.setText("Enqueue");

        ButtonDequeuePegawai.setText("Dequeue");

        ButtonDummyConst.setText("DummyConst");

        ButtonDummySet.setText("DummySet");

        LabelJudulTabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LabelJudulTabel.setText("Laporan Gaji Pegawai");

        TablePegawai.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "No", "NIP", "Nama", "Gol", "Jam Masuk", "Jam Pulang", "Alamat", "Lama", "Lembur", "Gaji Pokok", "Gaji Lembur", "Total Gaji"
            }
        ));
        jScrollPane1.setViewportView(TablePegawai);
        if (TablePegawai.getColumnModel().getColumnCount() > 0) {
            TablePegawai.getColumnModel().getColumn(0).setPreferredWidth(30);
            TablePegawai.getColumnModel().getColumn(1).setPreferredWidth(50);
            TablePegawai.getColumnModel().getColumn(1).setHeaderValue("NIP");
            TablePegawai.getColumnModel().getColumn(3).setPreferredWidth(30);
            TablePegawai.getColumnModel().getColumn(3).setHeaderValue("Gol");
            TablePegawai.getColumnModel().getColumn(4).setHeaderValue("Jam Masuk");
            TablePegawai.getColumnModel().getColumn(5).setHeaderValue("Jam Pulang");
            TablePegawai.getColumnModel().getColumn(6).setHeaderValue("Alamat");
            TablePegawai.getColumnModel().getColumn(9).setHeaderValue("Gaji Pokok");
            TablePegawai.getColumnModel().getColumn(10).setHeaderValue("Gaji Lembur");
        }

        jLabel3.setText("Nama :");

        jLabel4.setText("NIP :");

        jLabel5.setText("Alamat : ");

        jLabel6.setText("Waktu Masuk :");

        jLabel7.setText("Waktu Pulang :");

        jLabel8.setText("Golongan :");

        LabelRata.setText("Rata-Rata Gaji : ");

        LabelTerendah.setText("Gaji Terendah  : ");

        LabelTertinggi.setText("Gaji Tertinggi  : ");

        jLabel9.setText("Jam:");

        jLabel10.setText("Menit:");

        jLabel11.setText("Detik:");

        jLabel12.setText("Jam:");

        jLabel19.setText("Menit:");

        jLabel20.setText("Detik:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel11))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(49, 49, 49)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(TextFieldNama, javax.swing.GroupLayout.DEFAULT_SIZE, 71, Short.MAX_VALUE)
                            .addComponent(TextFieldNIP)
                            .addComponent(TextFieldAlamat)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.TRAILING))))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(TextFieldMenitMasuk)
                            .addComponent(TextFieldJamMasuk)
                            .addComponent(TextFieldDetikMasuk)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(74, 74, 74)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel12)
                            .addComponent(jLabel19)
                            .addComponent(jLabel20))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(TextFieldDetikPulang, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TextFieldMenitPulang, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(TextFieldJamPulang, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(73, 73, 73)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(ComboBoxGol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel8))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(470, 470, 470)
                        .addComponent(ButtonEnqueuePegawai)
                        .addGap(24, 24, 24)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ButtonDummyConst)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(ButtonDequeuePegawai)
                        .addComponent(ButtonDummySet)))
                .addGap(46, 46, 46))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(409, 409, 409)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(LabelRata, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(LabelTerendah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(LabelTertinggi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addComponent(LabelJudulTabel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(ButtonDummyConst))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TextFieldNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TextFieldJamMasuk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TextFieldJamPulang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ComboBoxGol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9)
                            .addComponent(jLabel12))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ButtonDummySet)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(TextFieldMenitMasuk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(TextFieldMenitPulang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel10)
                                        .addComponent(jLabel19))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addComponent(TextFieldNIP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(4, 4, 4)))))))
                .addGap(2, 2, 2)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TextFieldAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TextFieldDetikMasuk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TextFieldDetikPulang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(jLabel20))
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ButtonEnqueuePegawai)
                    .addComponent(ButtonDequeuePegawai))
                .addGap(18, 18, 18)
                .addComponent(LabelJudulTabel)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(LabelRata)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LabelTerendah)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LabelTertinggi)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Gaji Pegawai", jPanel1);

        TextFieldPlat.addActionListener(this::TextFieldPlatActionPerformed);

        ComboBoxJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        ButtonEqueueParkir.setText("Enqueue");

        ButtonDequeueParkir.setText("Dequeue");

        LabelJudulParkir.setText("Laporan Parkir");

        TableParkir.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "No", "Plat", "Jenis Kendaraan", "Status pemilik", "Lama", "Biaya Parkir"
            }
        ));
        jScrollPane2.setViewportView(TableParkir);
        if (TableParkir.getColumnModel().getColumnCount() > 0) {
            TableParkir.getColumnModel().getColumn(0).setPreferredWidth(30);
        }

        jLabel13.setText("Plat Kendaraan :");

        jLabel18.setText("Jenis :");

        ComboBoxStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel14.setText("Status :");

        ComboBoxPegawai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel15.setText("Pegawai :");

        TextFieldNamaUmum.setText("Nama");

        TextFieldAlamatUmum.setText("Alamat");

        jLabel16.setText("Nama Umum");

        jLabel17.setText("Alamat Umum");

        jLabel22.setText("Waktu Masuk :");

        TextFieldJamMasukParkir.setText("Jam");

        TextFieldMenitMasukParkir.setText("Menit");

        TextFieldDetikMasukParkir.setText("Detik");

        jLabel23.setText("Waktu Pulang :");

        TextFieldJamPulangParkir.setText("Jam");

        TextFieldMenitPulangParkir.setText("Menit");

        TextFieldDetikPulangParkir.setText("Detik");

        jLabel21.setText("Jam:");

        jLabel24.setText("Menit:");

        jLabel25.setText("Detik:");

        jLabel26.setText("Jam:");

        jLabel27.setText("Menit:");

        jLabel28.setText("Detik:");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jScrollPane2)
                        .addContainerGap())
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(TextFieldPlat)
                                .addComponent(jLabel13))
                            .addComponent(ComboBoxJenis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel18))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ComboBoxStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ComboBoxPegawai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel15))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(TextFieldNamaUmum)
                            .addComponent(TextFieldAlamatUmum)
                            .addComponent(jLabel16)
                            .addComponent(jLabel17))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(105, 105, 105)
                                .addComponent(LabelJudulParkir)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(43, 43, 43)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel21)
                                    .addComponent(jLabel24)
                                    .addComponent(jLabel25))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(TextFieldMenitMasukParkir)
                                    .addComponent(TextFieldJamMasukParkir)
                                    .addComponent(TextFieldDetikMasukParkir)
                                    .addComponent(jLabel22))
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                            .addGap(39, 39, 39)
                                            .addComponent(jLabel26))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(jLabel27)))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel28)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(TextFieldDetikPulangParkir, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(TextFieldMenitPulangParkir, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(TextFieldJamPulangParkir, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(7, 7, 7))
                                    .addComponent(jLabel23))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 116, Short.MAX_VALUE)
                                .addComponent(ButtonEqueueParkir)
                                .addGap(0, 0, 0)
                                .addComponent(ButtonDequeueParkir)
                                .addGap(26, 26, 26))))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(111, 111, 111)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(ButtonDequeueParkir)
                            .addComponent(ButtonEqueueParkir)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TextFieldDetikPulangParkir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel28)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel23)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TextFieldJamPulangParkir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel26))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TextFieldMenitPulangParkir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel27)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel16)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(TextFieldNamaUmum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel17)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(TextFieldAlamatUmum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel14)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(ComboBoxStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jLabel15)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(ComboBoxPegawai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel13)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(TextFieldPlat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jLabel18)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(ComboBoxJenis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel22)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TextFieldJamMasukParkir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel21))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TextFieldMenitMasukParkir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel24))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TextFieldDetikMasukParkir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel25))))
                .addGap(5, 5, 5)
                .addComponent(LabelJudulParkir)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(169, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Parkir", jPanel2);

        LabelJudul.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        LabelJudul.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LabelJudul.setText("Sistem Manajemen Gaji Pegawai dan Parkir");

        ButtonKeluar.setText("Keluar");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(ButtonKeluar)
                        .addGap(58, 58, 58))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jTabbedPane1)
                        .addContainerGap())
                    .addComponent(LabelJudul, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addComponent(LabelJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 573, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ButtonKeluar)
                .addGap(20, 20, 20))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TextFieldAlamatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TextFieldAlamatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TextFieldAlamatActionPerformed

    private void TextFieldNIPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TextFieldNIPActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TextFieldNIPActionPerformed

    private void TextFieldNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TextFieldNamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TextFieldNamaActionPerformed

    private void TextFieldPlatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TextFieldPlatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TextFieldPlatActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new GUIPegawaidanParkir().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButtonDequeueParkir;
    private javax.swing.JButton ButtonDequeuePegawai;
    private javax.swing.JButton ButtonDummyConst;
    private javax.swing.JButton ButtonDummySet;
    private javax.swing.JButton ButtonEnqueuePegawai;
    private javax.swing.JButton ButtonEqueueParkir;
    private javax.swing.JButton ButtonKeluar;
    private javax.swing.JComboBox<String> ComboBoxGol;
    private javax.swing.JComboBox<String> ComboBoxJenis;
    private javax.swing.JComboBox<String> ComboBoxPegawai;
    private javax.swing.JComboBox<String> ComboBoxStatus;
    private javax.swing.JLabel LabelJudul;
    private javax.swing.JLabel LabelJudulParkir;
    private javax.swing.JLabel LabelJudulTabel;
    private javax.swing.JLabel LabelRata;
    private javax.swing.JLabel LabelTerendah;
    private javax.swing.JLabel LabelTertinggi;
    private javax.swing.JTable TableParkir;
    private javax.swing.JTable TablePegawai;
    private javax.swing.JTextField TextFieldAlamat;
    private javax.swing.JTextField TextFieldAlamatUmum;
    private javax.swing.JTextField TextFieldDetikMasuk;
    private javax.swing.JTextField TextFieldDetikMasukParkir;
    private javax.swing.JTextField TextFieldDetikPulang;
    private javax.swing.JTextField TextFieldDetikPulangParkir;
    private javax.swing.JTextField TextFieldJamMasuk;
    private javax.swing.JTextField TextFieldJamMasukParkir;
    private javax.swing.JTextField TextFieldJamPulang;
    private javax.swing.JTextField TextFieldJamPulangParkir;
    private javax.swing.JTextField TextFieldMenitMasuk;
    private javax.swing.JTextField TextFieldMenitMasukParkir;
    private javax.swing.JTextField TextFieldMenitPulang;
    private javax.swing.JTextField TextFieldMenitPulangParkir;
    private javax.swing.JTextField TextFieldNIP;
    private javax.swing.JTextField TextFieldNama;
    private javax.swing.JTextField TextFieldNamaUmum;
    private javax.swing.JTextField TextFieldPlat;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JRadioButtonMenuItem jRadioButtonMenuItem1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    // End of variables declaration//GEN-END:variables
}
