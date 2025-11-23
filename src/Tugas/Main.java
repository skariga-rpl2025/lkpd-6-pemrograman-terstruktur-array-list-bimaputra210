package Tugas;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        Aplikasi apk = new Aplikasi();
        boolean mode = true;
        String nama, alamat;
        int npm, index, select;

        apk.tambahMahasiswa("Budi Akbar", "Apel", 123);
        apk.tambahMahasiswa(" Muhammad Maka", "Pir", 143);
        apk.tambahMahasiswa("Radit Palangkaraya", "Semanggi", 243);
        apk.tambahMahasiswa("Farid Sumedang", "Semangka", 122);

        while (mode) {
            System.out.println("=========================");
            System.out.println("Jumlah mahasiswa : " + apk.jumlahMahasiswa());
            System.out.println("=========================");
            System.out.println("1. Tampilkan Index Mahasiswa");
            System.out.println("2. Tambah Mahasiswa");
            System.out.println("3. Hapus Mahasiswa");
            System.out.println("4. Edit Data Mahasiswa");
            System.out.println("5. Cari Mahasiswa");
            System.out.println("0. Exit");
            System.out.println("=========================");
            select = Integer.parseInt(inp.nextLine());
            switch (select) {
                case 1:
                    for (int i = 0; i < apk.jumlahMahasiswa(); i++) {
                        Mahasiswa tinggi = apk.lihatMahasiswa(i);
                        System.out.println(i + ". " + tinggi.getNama());
                    }
                    break;
                case 2:
                    System.out.print("Masukkan Nama : ");
                    nama = inp.nextLine();
                    System.out.print("Masukkan Alamat (Langsung Nama Jalan) : ");
                    alamat = inp.nextLine();
                    System.out.print("Masukkan NPM : ");
                    npm = Integer.parseInt(inp.nextLine());
                    apk.tambahMahasiswa(nama, alamat, npm);
                    break;
                case 3:
                    System.out.print("Masukkan Index");
                    index = Integer.parseInt(inp.nextLine());
                    apk.hapusMahasiswa(index);
                    break;
                case 4:
                    System.out.print("Masukkan Index : ");
                    index = Integer.parseInt(inp.nextLine());
                    System.out.print("Nama di Ganti Dengan : ");
                    nama = inp.nextLine();
                    System.out.print("Alamat di Ganti Dengan (Langsung Nama Jalan) : ");
                    alamat = inp.nextLine();
                    System.out.print("NPM di Ganti Dengan : ");
                    npm = Integer.parseInt(inp.nextLine());
                    apk.gantiMahasiswa(index, nama, alamat, npm);
                    break;
                case 5:
                    System.out.println("=========================");
                    System.out.println("Metode Cari :");
                    System.out.println("1. Nama");
                    System.out.println("2. NPM");
                    System.out.println("=========================");

                    select = Integer.parseInt(inp.nextLine());
                    switch (select) {
                        case 1:
                            String cari = inp.nextLine();
                            Mahasiswa maha = apk.cariMahasiswaNama(cari);
                            if (maha == null) {
                                System.out.println("Buku tidak ditemukan");
                            } else {
                                System.out.println("Mahasiswa ditemukan\nNama : " + maha.getNama() + "\nNPM : " + maha.getNpm() + "\nAlamat : " + maha.getAlamat());
                            }
                            break;
                        case 2:
                            int raci = Integer.parseInt(inp.nextLine());
                            Mahasiswa siswa = apk.cariMahasiswaNpm(raci);
                            if (siswa == null) {
                                System.out.println("Buku tidak ditemukan");
                            } else {
                                System.out.println("Mahasiswa ditemukan\nNama : " + siswa.getNama() + "\nNPM : " + siswa.getNpm() + "\nAlamat : " + siswa.getAlamat());
                            }
                            break;
                        default:
                            System.out.println("Perintah Tidak Ditemukan");
                    }
                    break;
                case 0:
                    mode = false;
                    break;
                default:
                    System.out.println("Perintah Tidak Ditemukan");
                    break;
            }
            System.out.println("Keluar dari Menu?"); inp.nextLine();
            for (int i = 0; i < 500; i++) {
                System.out.println("");
            }
        }
    }
}
