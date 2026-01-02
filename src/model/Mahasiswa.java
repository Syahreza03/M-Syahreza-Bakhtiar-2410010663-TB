package model;

public class Mahasiswa {
    private String npm;
    private String nama;
    private String jurusan;
    private int angkatan;

    public Mahasiswa(String npm, String nama, String jurusan, int angkatan) {
        this.npm = npm;
        this.nama = nama;
        this.jurusan = jurusan;
        this.angkatan = angkatan;
    }

    public String getNpm() { return npm; }
    public String getNama() { return nama; }
    public String getJurusan() { return jurusan; }
    public int getAngkatan() { return angkatan; }

    public void setNama(String nama) { this.nama = nama; }
    public void setJurusan(String jurusan) { this.jurusan = jurusan; }
    public void setAngkatan(int angkatan) { this.angkatan = angkatan; }
}
