/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

/**
 *
 * @author madda
 */
import Controller.MovieController;
import Model.Movie;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * View Movie menggunakan Java Swing
 * Menerapkan konsep MVC: View hanya berinteraksi dengan Controller
 */
public class MovieView extends JFrame {

    // Controller
    private final MovieController controller;

    // Komponen tabel
    private JTable table;
    private DefaultTableModel tableModel;

    // Komponen form
    private JTextField txtJudul;
    private JTextField txtAlur;
    private JTextField txtPenokohan;
    private JTextField txtAkting;

    // Tombol
    private JButton btnTambah;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;

    // ID yang sedang dipilih
    private int selectedId = -1;

    public MovieView() {
        controller = new MovieController();
        initComponents();
        loadData();
    }

    private void initComponents() {
        setTitle("Manajemen Data Movie");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ===== Panel Tabel (Kiri) =====
        String[] kolom = {"ID", "Judul", "Alur", "Penokohan", "Akting", "Nilai"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };

        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getColumnModel().getColumn(0).setMaxWidth(40);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(400, 0));
        add(scrollPane, BorderLayout.CENTER);

        // ===== Panel Form (Kanan) =====
        JPanel panelForm = new JPanel();
        panelForm.setLayout(new GridBagLayout());
        panelForm.setPreferredSize(new Dimension(220, 0));
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.weightx = 1.0;

        // Judul
        gbc.gridx = 0; gbc.gridy = 0;
        panelForm.add(new JLabel("Judul"), gbc);
        gbc.gridy = 1;
        txtJudul = new JTextField();
        panelForm.add(txtJudul, gbc);

        // Alur
        gbc.gridy = 2;
        panelForm.add(new JLabel("Alur"), gbc);
        gbc.gridy = 3;
        txtAlur = new JTextField();
        panelForm.add(txtAlur, gbc);

        // Penokohan
        gbc.gridy = 4;
        panelForm.add(new JLabel("Penokohan"), gbc);
        gbc.gridy = 5;
        txtPenokohan = new JTextField();
        panelForm.add(txtPenokohan, gbc);

        // Akting
        gbc.gridy = 6;
        panelForm.add(new JLabel("Akting"), gbc);
        gbc.gridy = 7;
        txtAkting = new JTextField();
        panelForm.add(txtAkting, gbc);

        // Spacer
        gbc.gridy = 8;
        gbc.weighty = 1.0;
        panelForm.add(new JLabel(), gbc);
        gbc.weighty = 0;

        // Tombol Tambah
        gbc.gridy = 9;
        btnTambah = new JButton("Tambah");
        btnTambah.setBackground(new Color(70, 130, 180));
        btnTambah.setForeground(Color.WHITE);
        panelForm.add(btnTambah, gbc);

        // Tombol Update
        gbc.gridy = 10;
        btnUpdate = new JButton("Update");
        btnUpdate.setBackground(new Color(60, 179, 113));
        btnUpdate.setForeground(Color.WHITE);
        panelForm.add(btnUpdate, gbc);

        // Tombol Delete
        gbc.gridy = 11;
        btnDelete = new JButton("Delete");
        btnDelete.setBackground(new Color(220, 80, 80));
        btnDelete.setForeground(Color.WHITE);
        panelForm.add(btnDelete, gbc);

        // Tombol Clear
        gbc.gridy = 12;
        btnClear = new JButton("Clear");
        panelForm.add(btnClear, gbc);

        add(panelForm, BorderLayout.EAST);

        // ===== Event Listeners =====

        // Klik baris tabel → isi form
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    selectedId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
                    txtJudul.setText(tableModel.getValueAt(row, 1).toString());
                    txtAlur.setText(tableModel.getValueAt(row, 2).toString());
                    txtPenokohan.setText(tableModel.getValueAt(row, 3).toString());
                    txtAkting.setText(tableModel.getValueAt(row, 4).toString());
                }
            }
        });

        // Tombol Tambah
        btnTambah.addActionListener(e -> aksiTambah());

        // Tombol Update
        btnUpdate.addActionListener(e -> aksiUpdate());

        // Tombol Delete
        btnDelete.addActionListener(e -> aksiDelete());

        // Tombol Clear
        btnClear.addActionListener(e -> clearForm());
    }

    // ===== Aksi Tambah =====
    private void aksiTambah() {
        if (!validasiForm()) return;
        try {
            String judul = txtJudul.getText().trim();
            double alur = Double.parseDouble(txtAlur.getText().trim());
            double penokohan = Double.parseDouble(txtPenokohan.getText().trim());
            double akting = Double.parseDouble(txtAkting.getText().trim());

            if (!validasiNilai(alur, penokohan, akting)) return;

            boolean berhasil = controller.tambahMovie(judul, alur, penokohan, akting);
            if (berhasil) {
                JOptionPane.showMessageDialog(this, "Data Movie Berhasil Ditambahkan", "Message", JOptionPane.INFORMATION_MESSAGE);
                loadData();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menambahkan data!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Nilai alur, penokohan, dan akting harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ===== Aksi Update =====
    private void aksiUpdate() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin diupdate!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validasiForm()) return;
        try {
            String judul = txtJudul.getText().trim();
            double alur = Double.parseDouble(txtAlur.getText().trim());
            double penokohan = Double.parseDouble(txtPenokohan.getText().trim());
            double akting = Double.parseDouble(txtAkting.getText().trim());

            if (!validasiNilai(alur, penokohan, akting)) return;

            boolean berhasil = controller.updateMovie(selectedId, judul, alur, penokohan, akting);
            if (berhasil) {
                JOptionPane.showMessageDialog(this, "Data Movie Berhasil Diupdate", "Message", JOptionPane.INFORMATION_MESSAGE);
                loadData();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal mengupdate data!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Nilai alur, penokohan, dan akting harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ===== Aksi Delete =====
    private void aksiDelete() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Yakin ingin menghapus data ini?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            boolean berhasil = controller.deleteMovie(selectedId);
            if (berhasil) {
                JOptionPane.showMessageDialog(this, "Data Movie Berhasil Dihapus", "Message", JOptionPane.INFORMATION_MESSAGE);
                loadData();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ===== Load data ke tabel =====
    private void loadData() {
        tableModel.setRowCount(0);
        List<Movie> list = controller.getAllMovie();
        for (Movie m : list) {
            tableModel.addRow(new Object[]{
                m.getId(),
                m.getJudul(),
                m.getAlur(),
                m.getPenokohan(),
                m.getAkting(),
                String.format("%.2f", m.getNilai())
            });
        }
    }

    // ===== Validasi form tidak kosong =====
    private boolean validasiForm() {
        if (txtJudul.getText().trim().isEmpty()
                || txtAlur.getText().trim().isEmpty()
                || txtPenokohan.getText().trim().isEmpty()
                || txtAkting.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    // ===== Validasi nilai 0-5 =====
    private boolean validasiNilai(double alur, double penokohan, double akting) {
        if (alur < 0 || alur > 10 || penokohan < 0 || penokohan > 10 || akting < 0 || akting > 10) {
            JOptionPane.showMessageDialog(this, "Nilai harus antara 0 sampai 10!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    // ===== Clear form =====
    private void clearForm() {
        selectedId = -1;
        txtJudul.setText("");
        txtAlur.setText("");
        txtPenokohan.setText("");
        txtAkting.setText("");
        table.clearSelection();
    }
}
