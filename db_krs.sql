-- Buat Database
CREATE DATABASE IF NOT EXISTS db_krs;
USE db_krs;

-- Tabel Mahasiswa
CREATE TABLE IF NOT EXISTS mahasiswa (
    npm VARCHAR(20) PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    jurusan VARCHAR(50) NOT NULL,
    angkatan INT NOT NULL
);

-- Tabel Mata Kuliah
CREATE TABLE IF NOT EXISTS matakuliah (
    kode_mk VARCHAR(20) PRIMARY KEY,
    nama_mk VARCHAR(100) NOT NULL,
    sks INT NOT NULL
);

-- Data Contoh Mahasiswa
INSERT INTO mahasiswa (npm, nama, jurusan, angkatan) VALUES 
('2410010001', 'Ahmad Rizki', 'Teknik Informatika', 2024),
('2410010002', 'Siti Nurhaliza', 'Sistem Informasi', 2024),
('2410010003', 'Budi Santoso', 'Teknik Informatika', 2023);

-- Data Contoh Mata Kuliah
INSERT INTO matakuliah (kode_mk, nama_mk, sks) VALUES 
('MK001', 'Pemrograman Java', 3),
('MK002', 'Basis Data', 3),
('MK003', 'Algoritma', 2);
