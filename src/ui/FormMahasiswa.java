package ui;

import dao.MahasiswaDAO;
import model.Mahasiswa;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;

public class FormMahasiswa extends JFrame {
    
    private JLabel lblNpm = new JLabel("NPM");
    private JLabel lblNama = new JLabel("Nama");
    private JLabel lblJurusan = new JLabel("Jurusan");
    private JLabel lblAngkatan = new JLabel("Angkatan");
    
    private JTextField txtNpm = new JTextField();
    private JTextField txtNama = new JTextField();
    private JTextField txtJurusan = new JTextField();
    private JTextField txtAngkatan = new JTextField();
    
    private JButton btnSimpan = new JButton("Simpan");
    private JButton btnEdit = new JButton("Edit");
    private JButton btnHapus = new JButton("Hapus");
    private JButton btnRefresh = new JButton("Refresh");
    
    private JTable tabelMhs;
    private DefaultTableModel tableModel;
    private JScrollPane scrollPane;
    
    public FormMahasiswa() {
        initComponents();
        loadTabel();
    }
    
    private void initComponents() {
        setTitle("Form Data Mahasiswa");
        setSize(600, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        
        // Labels
        lblNpm.setBounds(30, 20, 80, 25);
        lblNama.setBounds(30, 55, 80, 25);
        lblJurusan.setBounds(30, 90, 80, 25);
        lblAngkatan.setBounds(30, 125, 80, 25);
        
        // Text Fields
        txtNpm.setBounds(120, 20, 150, 25);
        txtNama.setBounds(120, 55, 150, 25);
        txtJurusan.setBounds(120, 90, 150, 25);
        txtAngkatan.setBounds(120, 125, 150, 25);
        
        // Buttons
        btnSimpan.setBounds(30, 170, 80, 30);
        btnEdit.setBounds(120, 170, 80, 30);
        btnHapus.setBounds(210, 170, 80, 30);
        btnRefresh.setBounds(300, 170, 90, 30);
        
        // Table
        String[] columns = {"NPM", "Nama", "Jurusan", "Angkatan"};
        tableModel = new DefaultTableModel(columns, 0);
        tabelMhs = new JTable(tableModel);
        scrollPane = new JScrollPane(tabelMhs);
        scrollPane.setBounds(30, 220, 530, 220);
        
        // Add components
        add(lblNpm);
        add(lblNama);
        add(lblJurusan);
        add(lblAngkatan);
        add(txtNpm);
        add(txtNama);
        add(txtJurusan);
        add(txtAngkatan);
        add(btnSimpan);
        add(btnEdit);
        add(btnHapus);
        add(btnRefresh);
        add(scrollPane);
        
        // Button Actions
        btnSimpan.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                simpanData();
            }
        });
        
        btnEdit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                editData();
            }
        });
        
        btnHapus.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                hapusData();
            }
        });
        
        btnRefresh.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadTabel();
                clearForm();
            }
        });
        
        // Table click listener
        tabelMhs.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = tabelMhs.getSelectedRow();
                txtNpm.setText(tableModel.getValueAt(row, 0).toString());
                txtNama.setText(tableModel.getValueAt(row, 1).toString());
                txtJurusan.setText(tableModel.getValueAt(row, 2).toString());
                txtAngkatan.setText(tableModel.getValueAt(row, 3).toString());
            }
        });
    }
    
    private void loadTabel() {
        tableModel.setRowCount(0);
        ArrayList<Mahasiswa> data = MahasiswaDAO.getAll();
        for (Mahasiswa m : data) {
            tableModel.addRow(new Object[]{
                m.getNpm(),
                m.getNama(),
                m.getJurusan(),
                m.getAngkatan()
            });
        }
    }
    
    private void simpanData() {
        if (!validasiInput()) {
            return;
        }
        try {
            Mahasiswa m = new Mahasiswa(
                txtNpm.getText().trim(),
                txtNama.getText().trim(),
                txtJurusan.getText().trim(),
                Integer.parseInt(txtAngkatan.getText().trim())
            );
            MahasiswaDAO.insert(m);
            loadTabel();
            clearForm();
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Angkatan harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void editData() {
        if (!validasiInput()) {
            return;
        }
        try {
            Mahasiswa m = new Mahasiswa(
                txtNpm.getText().trim(),
                txtNama.getText().trim(),
                txtJurusan.getText().trim(),
                Integer.parseInt(txtAngkatan.getText().trim())
            );
            MahasiswaDAO.update(m);
            loadTabel();
            clearForm();
            JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Angkatan harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void hapusData() {
        if (txtNpm.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Yakin ingin menghapus data ini?", 
            "Konfirmasi", 
            JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            MahasiswaDAO.delete(txtNpm.getText().trim());
            loadTabel();
            clearForm();
            JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
        }
    }
    
    private boolean validasiInput() {
        if (txtNpm.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "NPM tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            txtNpm.requestFocus();
            return false;
        }
        if (txtNama.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            txtNama.requestFocus();
            return false;
        }
        if (txtJurusan.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Jurusan tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            txtJurusan.requestFocus();
            return false;
        }
        if (txtAngkatan.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Angkatan tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            txtAngkatan.requestFocus();
            return false;
        }
        try {
            int angkatan = Integer.parseInt(txtAngkatan.getText().trim());
            if (angkatan < 2000 || angkatan > 2030) {
                JOptionPane.showMessageDialog(this, "Angkatan harus antara 2000-2030!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                txtAngkatan.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Angkatan harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
            txtAngkatan.requestFocus();
            return false;
        }
        return true;
    }
    
    private void clearForm() {
        txtNpm.setText("");
        txtNama.setText("");
        txtJurusan.setText("");
        txtAngkatan.setText("");
        txtNpm.requestFocus();
        tabelMhs.clearSelection();
    }
    
    public static void main(String[] args) {
        new FormMahasiswa().setVisible(true);
    }
}
