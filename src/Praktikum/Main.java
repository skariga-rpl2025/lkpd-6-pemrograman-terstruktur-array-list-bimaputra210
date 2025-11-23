package Praktikum;

public class Main {

    public static void main(String[] args) {
        Perpustakaan perpus = new Perpustakaan();

        perpus.tambahBuku("Belajar JAVA", "Umar Bakrie");
        perpus.tambahBuku("Java untuk Pemula", "Amir Mahmud");
        perpus.tambahBuku("Java untuk Ahli", "Salim Iklim");
        System.out.println("Jumlah buku : " + perpus.jumlahBuku());
        perpus.tambahBuku("Java untuk Mahasiswa", "Farid Akbar");

        String cari = "Pemula";
        System.out.println("Cari buku dengan kata kunci : " + cari);
        Buku buku = perpus.cariBuku(cari);
        if (buku == null) {
            System.out.println("Buku tidak ditemukan");
        } else {
            System.out.println("Buku ditemukan dengan judul : " + buku.getJudul() + ", pengarang : " + buku.getPengarang());
        }
        perpus.gantiBuku(0, "Belajar JAVA Baru", "Umar Bakrie Salim");
        buku = perpus.lihatBuku(0);
        System.out.println("Buku diganti dengan judul : " + buku.getJudul() + ", pengarang : " + buku.getPengarang());

        perpus.hapusBuku(0);
        System.out.println("Jumlah buku: " + perpus.jumlahBuku());
    }
}
