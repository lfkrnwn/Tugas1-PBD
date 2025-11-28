import java.util.Scanner;

// 1. Class Menu untuk merepresentasikan data (Sesuai Petunjuk)
class Menu {
    String nama;
    double harga;
    String kategori;

    // Constructor
    public Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

// 2. Class Main (Kelas Utama)
public class Main {
    
    // Inisialisasi Scanner dan Array Menu sebagai atribut global agar bisa diakses semua method
    static Scanner scanner = new Scanner(System.in);
    static Menu[] daftarMenu = new Menu[8]; // Array ukuran 8 (4 Makanan + 4 Minuman)

    public static void main(String[] args) {
        // A. Inisialisasi Data Menu ke dalam Array
        inisialisasiMenu();

        // B. Tampilkan Menu
        tampilkanMenu();

        // C. Proses Pemesanan (Maksimal 4 item sesuai soal)
        // Kita menggunakan array untuk menyimpan pesanan sementara
        String[] namaPesanan = new String[4];
        int[] qtyPesanan = new int[4];
        
        System.out.println("\n--- SILAKAN INPUT PESANAN (Maksimal 4 Menu) ---");
        System.out.println("Format: Ketik nama menu persis sesuai daftar, lalu enter jumlah.");
        System.out.println("Jika selesai sebelum 4 menu, ketik '-' pada nama menu.");

        // Input Item 1
        System.out.print("Pesanan 1 (Nama Menu): ");
        namaPesanan[0] = scanner.nextLine();
        if (!namaPesanan[0].equals("-")) {
            System.out.print("Jumlah: ");
            qtyPesanan[0] = scanner.nextInt();
            scanner.nextLine(); // Konsumsi newline
        }

        // Input Item 2
        System.out.print("Pesanan 2 (Nama Menu): ");
        namaPesanan[1] = scanner.nextLine();
        if (!namaPesanan[1].equals("-")) {
            System.out.print("Jumlah: ");
            qtyPesanan[1] = scanner.nextInt();
            scanner.nextLine();
        }

        // Input Item 3
        System.out.print("Pesanan 3 (Nama Menu): ");
        namaPesanan[2] = scanner.nextLine();
        if (!namaPesanan[2].equals("-")) {
            System.out.print("Jumlah: ");
            qtyPesanan[2] = scanner.nextInt();
            scanner.nextLine();
        }

        // Input Item 4
        System.out.print("Pesanan 4 (Nama Menu): ");
        namaPesanan[3] = scanner.nextLine();
        if (!namaPesanan[3].equals("-")) {
            System.out.print("Jumlah: ");
            qtyPesanan[3] = scanner.nextInt();
            scanner.nextLine();
        }

        // D. Hitung dan Cetak Struk
        cetakStruk(namaPesanan, qtyPesanan);
    }

    // Method untuk mengisi data ke Array (Tanpa Loop)
    static void inisialisasiMenu() {
        // Kategori Makanan
        daftarMenu[0] = new Menu("Nasi Goreng", 25000, "Makanan");
        daftarMenu[1] = new Menu("Ayam Bakar", 30000, "Makanan");
        daftarMenu[2] = new Menu("Sate Ayam", 20000, "Makanan");
        daftarMenu[3] = new Menu("Mie Goreng", 18000, "Makanan");
        
        // Kategori Minuman
        daftarMenu[4] = new Menu("Es Teh Manis", 5000, "Minuman");
        daftarMenu[5] = new Menu("Jus Jeruk", 12000, "Minuman");
        daftarMenu[6] = new Menu("Kopi Hitam", 10000, "Minuman");
        daftarMenu[7] = new Menu("Air Mineral", 4000, "Minuman");
    }

    // Method Menampilkan Menu (Tanpa Loop - Manual Print sesuai index)
    static void tampilkanMenu() {
        System.out.println("======================================");
        System.out.println("        RESTORAN RASA NUSANTARA       ");
        System.out.println("======================================");
        System.out.println("KATEGORI: MAKANAN");
        // Mengakses Array secara manual
        System.out.println("1. " + daftarMenu[0].nama + " \t- Rp " + (int)daftarMenu[0].harga);
        System.out.println("2. " + daftarMenu[1].nama + " \t- Rp " + (int)daftarMenu[1].harga);
        System.out.println("3. " + daftarMenu[2].nama + " \t- Rp " + (int)daftarMenu[2].harga);
        System.out.println("4. " + daftarMenu[3].nama + " \t- Rp " + (int)daftarMenu[3].harga);
        
        System.out.println("\nKATEGORI: MINUMAN");
        System.out.println("5. " + daftarMenu[4].nama + " \t- Rp " + (int)daftarMenu[4].harga);
        System.out.println("6. " + daftarMenu[5].nama + " \t- Rp " + (int)daftarMenu[5].harga);
        System.out.println("7. " + daftarMenu[6].nama + " \t- Rp " + (int)daftarMenu[6].harga);
        System.out.println("8. " + daftarMenu[7].nama + " \t- Rp " + (int)daftarMenu[7].harga);
        System.out.println("======================================");
    }

    // Method Helper untuk mencari Index Menu berdasarkan Nama (Implementasi If-Else If pengganti Loop)
    static int cariIndexMenu(String nama) {
        if (nama.equalsIgnoreCase(daftarMenu[0].nama)) return 0;
        else if (nama.equalsIgnoreCase(daftarMenu[1].nama)) return 1;
        else if (nama.equalsIgnoreCase(daftarMenu[2].nama)) return 2;
        else if (nama.equalsIgnoreCase(daftarMenu[3].nama)) return 3;
        else if (nama.equalsIgnoreCase(daftarMenu[4].nama)) return 4;
        else if (nama.equalsIgnoreCase(daftarMenu[5].nama)) return 5;
        else if (nama.equalsIgnoreCase(daftarMenu[6].nama)) return 6;
        else if (nama.equalsIgnoreCase(daftarMenu[7].nama)) return 7;
        else return -1; // Tidak ditemukan
    }

    // Method Utama Penghitungan dan Pencetakan
    static void cetakStruk(String[] namaPesanan, int[] qty) {
        double totalBiaya = 0;
        double subTotalItem = 0;
        
        System.out.println("\n\n");
        System.out.println("============= STRUK PESANAN =============");
        
        // --- PROSES ITEM 1 ---
        // Nested IF: Cek apakah input valid ("-" artinya kosong)
        if (!namaPesanan[0].equals("-")) {
            int idx = cariIndexMenu(namaPesanan[0]);
            // Struktur Keputusan: Validasi apakah menu ada di database
            if (idx != -1) {
                double subTotal = daftarMenu[idx].harga * qty[0];
                totalBiaya += subTotal;
                System.out.printf("%-15s x%d \t: Rp %.0f\n", daftarMenu[idx].nama, qty[0], subTotal);
            } else {
                System.out.println("Item 1 tidak ditemukan di menu.");
            }
        }

        // --- PROSES ITEM 2 ---
        if (!namaPesanan[1].equals("-")) {
            int idx = cariIndexMenu(namaPesanan[1]);
            if (idx != -1) {
                double subTotal = daftarMenu[idx].harga * qty[1];
                totalBiaya += subTotal;
                System.out.printf("%-15s x%d \t: Rp %.0f\n", daftarMenu[idx].nama, qty[1], subTotal);
            }
        }

        // --- PROSES ITEM 3 ---
        if (!namaPesanan[2].equals("-")) {
            int idx = cariIndexMenu(namaPesanan[2]);
            if (idx != -1) {
                double subTotal = daftarMenu[idx].harga * qty[2];
                totalBiaya += subTotal;
                System.out.printf("%-15s x%d \t: Rp %.0f\n", daftarMenu[idx].nama, qty[2], subTotal);
            }
        }

        // --- PROSES ITEM 4 ---
        if (!namaPesanan[3].equals("-")) {
            int idx = cariIndexMenu(namaPesanan[3]);
            if (idx != -1) {
                double subTotal = daftarMenu[idx].harga * qty[3];
                totalBiaya += subTotal;
                System.out.printf("%-15s x%d \t: Rp %.0f\n", daftarMenu[idx].nama, qty[3], subTotal);
            }
        }

        System.out.println("-----------------------------------------");
        System.out.printf("Total Item \t\t: Rp %.0f\n", totalBiaya);

        // --- LOGIKA DISKON & PENAWARAN (Keputusan Majemuk) ---
        double diskon = 0;
        String infoPenawaran = "-";

        // 1. Cek Diskon 10% jika > 100.000
        if (totalBiaya > 100000) {
            diskon = totalBiaya * 0.10;
        }

        // 2. Cek Penawaran Buy 1 Get 1 jika > 50.000 (Nested IF implementation)
        if (totalBiaya > 50000) {
            // Kita anggap jika total > 50k, user berhak klaim.
            // Dalam implementasi nyata tanpa loop, mengecek kategori item satu persatu sangat panjang,
            // jadi kita berikan voucher info saja sesuai soal.
            infoPenawaran = "DAPAT VOUCHER: BUY 1 GET 1 MINUMAN";
        }

        // Perhitungan Akhir
        double biayaLayanan = 20000;
        double totalSetelahDiskon = totalBiaya - diskon;
        double pajak = totalSetelahDiskon * 0.10; // Pajak 10%
        double grandTotal = totalSetelahDiskon + pajak + biayaLayanan;

        // Cetak Rincian Biaya
        if (diskon > 0) {
            System.out.printf("Diskon (10%%) \t\t: -Rp %.0f\n", diskon);
        }
        
        System.out.printf("Pajak (10%%) \t\t: Rp %.0f\n", pajak);
        System.out.printf("Biaya Layanan \t\t: Rp %.0f\n", biayaLayanan);
        System.out.println("-----------------------------------------");
        System.out.printf("TOTAL BAYAR \t\t: Rp %.0f\n", grandTotal);
        
        System.out.println("\nInfo Penawaran Khusus:");
        System.out.println(infoPenawaran);
        System.out.println("=========================================");
    }
}