package ui;

import javax.swing.*;
import java.awt.event.*;

public class MainMenu extends JFrame {
    
    JButton btnMhs = new JButton("Data Mahasiswa");
    JButton btnMataKuliah = new JButton("Data Mata Kuliah");
    
    public MainMenu() {
        setTitle("Menu Utama KRS");
        setSize(350, 250);
        setLayout(null);
        setLocationRelativeTo(null);
        
        btnMhs.setBounds(90, 40, 160, 35);
        btnMataKuliah.setBounds(90, 90, 160, 35);
        
        add(btnMhs);
        add(btnMataKuliah);
        
        // Action untuk membuka Form Mahasiswa
        btnMhs.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new FormMahasiswa().setVisible(true);
            }
        });
        
        // Action untuk membuka Form Mata Kuliah
        btnMataKuliah.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new FormMataKuliah().setVisible(true);
            }
        });
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    
    public static void main(String[] args) {
        new MainMenu().setVisible(true);
    }
}