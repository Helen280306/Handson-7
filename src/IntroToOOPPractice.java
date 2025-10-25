import java.util.Scanner;

public class IntroToOOPPractice {
    public static void main(String[] args) {
        System.out.println("=== SEBELUM OOP: CARA PROSEDURAL ===");

        String namaMhs1 = "Naomi Miracle";
        String nimMhs1 = "2480303";
        String jurusanMhs1 = "Sistem Informasi";
        double ipkMhs1 = 3.6;

        String namaMhs2 = "Airlangga Kendrick";
        String nimMhs2 = "2481911";
        String jurusanMhs2 = "Teknik Komputer";
        double ipkMhs2 = 3.8;

        String namaMhs3 = "Ronaldo Worabai ";
        String nimMhs3 = "2482803";
        String jurusanMhs3 = "Teknik Informatika";
        double ipkMhs3 = 3.3;

        System.out.println("Mahasiswa 1: " + namaMhs1 + " (" + nimMhs1 +"), " + jurusanMhs1 + ", + IPK: " + ipkMhs1);
        System.out.println("Mahasiswa 2: " + namaMhs2 + " (" + nimMhs2 +"), " + jurusanMhs2 + ", + IPK: " + ipkMhs2);
        System.out.println("Mahasiswa 3: " + namaMhs3 + " (" + nimMhs3 +"), " + jurusanMhs3 + ", + IPK: " + ipkMhs3);

        System.out.println("\n=== DENGAN OOP: CARA PROCEDURAL ===");

        System.out.println("\n=== DENGAN OOP: CARA OBJECT-ORIENTED ===");

        Mahasiswa m1 = new Mahasiswa("Naomi Miracle", "2480303", "Sistem Informasi", 3.6);
        Mahasiswa m2 = new Mahasiswa("Airlangga Kendrick", "2481911", "Teknik Komputer", 3.8);
        Mahasiswa m3 = new Mahasiswa("Ronaldo Worabai", "2482803", "Teknik Informatika", 3.3);

        m1.tampilkanInfo();
        m2.tampilkanInfo();
        m3.tampilkanInfo();

        System.out.println("\n=== ANALOGI DUNIA NYATA ===");

        Buku buku1 = new Buku("Pemograman Java", "Andi", "978-602-1111-22-3", 2021, true);
        Buku buku2 = new Buku("Dasar Jaringan Komputer", "Roy", "978-602-2222-33-4", 2020, true);

        Perpustakaan perpus = new Perpustakaan();
        perpus.tambahBuku(buku1);
        perpus.tambahBuku(buku2);

        System.out.println("\nSebelum peminjaman:");
        perpus.tampilkanSemuaBuku();

        System.out.println("\nProses peminjaman:");
        perpus.pinjamBuku("Pemrograman Java", m1);

        System.out.println("\nSetelah peminjaman:");
        perpus.tampilkanSemuaBuku();

        System.out.println("\n=== KEUNTUNGAN OOP ===");
    }
}

class Mahasiswa {
    String nama;
    String nim;
    String jurusan;
    double ipk;

    Mahasiswa(String nama, String nim, String jurusan, double ipk){
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    void tampilkanInfo() {
        System.out.println("Nama: " + nama + " | NIM: " + nim + " | Jurusan: " + jurusan + " | IPK: " + ipk + " | Lulus: " + (isLulus() ? "Ya" : "Tidak") + " | Predikat: " + getPredikat());
    }

    boolean isLulus(){
        return ipk >= 2.75;
    }

    String getPredikat(){
        if (ipk >= 3.75)
            return "Cumlaude";
        else if (ipk >= 3.5)
            return "Sangat Baik";
        else if (ipk >= 3.0)
            return "Baik";
        else if (ipk >= 2.75)
            return "Cukup";
        else
            return "Perlu Perbaikan";
    }
}

class Buku {
    String judul;
    String penulis;
    String isbn;
    int tahunTerbit;
    boolean tersedia;

    Buku(String judul, String penulis, String isbn, int tahunTerbit, boolean tersedia){
        this.judul = judul;
        this.penulis = penulis;
        this.isbn = isbn;
        this.tahunTerbit = tahunTerbit;
        this.tersedia = tersedia;
    }

    void tampilkanInfo(){
        System.out.println(
                "Judul: " + judul + " | Penulis: " + penulis + " | Tahun: " + tahunTerbit + " | Tersedia: " + (tersedia ? "Ya" : "Tidak"));
    }

    void pinjam(){
        if(tersedia){
            tersedia = false;
            System.out.println("Buku \"" + judul + "\" berhasil dipinjam.");
        } else {
            System.out.println("Buku \"" + judul + "\" sedang tidak tersedia.");
        }
    }

    void kembalikan(){
        tersedia = true;
        System.out.println("Buku\"" + judul + "\" telah dikembalikan.");
    }
}

class Perpustakaan {
    Buku[] daftarBuku = new Buku[10];
    int jumlahBuku = 0;

    void tambahBuku(Buku buku) {
        if (jumlahBuku < daftarBuku.length){
            daftarBuku[jumlahBuku++] = buku;
        } else {
            System.out.println("Perpustakaan penuh,tidak bisa menambah buku lagi.");
        }
    }

    void tampilkanSemuaBuku(){
        for (int i = 0; i < daftarBuku.length; i++){
            if (daftarBuku[i] != null) {
                daftarBuku[i].tampilkanInfo();
            }
        }
    }

    void pinjamBuku(String judul, Mahasiswa peminjam){
        for (int i = 0; i <jumlahBuku; i++){
            if (daftarBuku[i].judul.equalsIgnoreCase(judul)){
                System.out.println(peminjam.nama + " meminjam buku \"" + judul + "\"");
                daftarBuku[i].pinjam();
                return;
            }
        }
        System.out.println("Buku dengan judul \"" + judul + "\" tidak ditemukan.");
    }
}


