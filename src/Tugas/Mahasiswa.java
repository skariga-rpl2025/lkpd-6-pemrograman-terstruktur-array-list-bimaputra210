package Tugas;

public class Mahasiswa {
    private final String nama;
    private final String alamat;
    private final int npm;
    
    public Mahasiswa(String nama, String alamat, int npm) {
        this.nama = nama;
        this.alamat = alamat;
        this.npm = npm;
    }
    public String getNama() {
        return nama;
    }
    public String getAlamat() {
        return "Jl. " + alamat;
    }
    public int getNpm() {
        return npm;
    }
    public String tampil() {
        return "Nama : " + nama + "\nNPM : " + npm + "\nAlamat : " + alamat;
    }
}
