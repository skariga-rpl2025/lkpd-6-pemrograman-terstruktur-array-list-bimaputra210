package Tugas;

import java.util.ArrayList;

public class Aplikasi {

    private ArrayList<Mahasiswa> mahasiswa = new ArrayList<>();

    public int jumlahMahasiswa() {
        return mahasiswa.size();
    }

    public void tambahMahasiswa(String nama, String alamat, int npm) {
        mahasiswa.add(new Mahasiswa(nama, alamat, npm));
    }

    public void gantiMahasiswa(int index, String nama, String alamat, int npm) {
        mahasiswa.set(index, new Mahasiswa(nama, alamat, npm));
    }

    public void hapusMahasiswa(int index) {
        mahasiswa.remove(index);
    }

    public Mahasiswa lihatMahasiswa(int index) {
        return mahasiswa.get(index);
    }

    public Mahasiswa cariMahasiswaNpm(int npm) {
        for (Mahasiswa maha : mahasiswa) {
            if (maha.getNpm() == npm) {
                return maha;
            }
        }
        return null;
    }

    public Mahasiswa cariMahasiswaNama(String nama) {
        for (Mahasiswa maha : mahasiswa) {
            if (maha.getNama().contains(nama)) {
                return maha;
            }
        }
        return null;
    }

    public int cariIndexMahasiswa(Mahasiswa mahasiswa) {
        for (int i = 0; i < this.mahasiswa.size(); i++) {
            if (this.mahasiswa.get(i).equals(mahasiswa)) {
                return i;
            }
        }
        return -1;
    }
}
