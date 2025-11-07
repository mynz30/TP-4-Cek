import java.util.ArrayList;
import java.util.Scanner;

public class PTBurhan {
    private String namaPerusahaan;
    private ArrayList<Kurir> listKurir;
    private ArrayList<Paket> listPaket;

    public PTBurhan(String nama) {
        this.namaPerusahaan = nama;
        this.listKurir = new ArrayList<>();
        this.listPaket = new ArrayList<>();
    }

    // Menambahkan kurir ke perusahaan
    public void tambahKurir(Kurir kurir) {
        // Validasi nama kurir tidak duplikat
        for (Kurir k : listKurir) {
            if (k.getNamaKurir().equalsIgnoreCase(kurir.getNamaKurir())) {
                System.out.println("Kurir dengan nama " + kurir.getNamaKurir() + " sudah ada!");
                return;
            }
        }
        listKurir.add(kurir);
        System.out.println("Kurir " + kurir.getNamaKurir() + " bergabung ke " + namaPerusahaan);
    }

    // Menambahkan paket ke sistem
    public void tambahPaket(Paket paket) {
        listPaket.add(paket);
        System.out.println("Paket baru untuk " + paket.getNamaPenerima() + " dimasukkan ke sistem " + namaPerusahaan);
    }

    // Menampilkan semua kurir
    public void tampilkanSemuaKurir() {
        System.out.println("=== Daftar Kurir di " + namaPerusahaan + " ===");
        for (Kurir kurir : listKurir) {
            kurir.detailKurir();
        }
    }

    // Menampilkan semua paket
    public void tampilkanSemuaPaket() {
        System.out.println("=== Daftar Paket di " + namaPerusahaan + " ===");
        for (Paket paket : listPaket) {
            paket.detailPaket();
        }
    }

    // Assign paket ke kurir
    public void assignPaketKeKurir(Scanner scanner) {
        if (listKurir.isEmpty()) {
            System.out.println("Belum ada kurir di sistem!");
            return;
        }
        if (listPaket.isEmpty()) {
            System.out.println("Belum ada paket di sistem!");
            return;
        }

        System.out.println("=== Daftar Kurir ===");
        for (int i = 0; i < listKurir.size(); i++) {
            System.out.println((i + 1) + ". " + listKurir.get(i).getNamaKurir());
        }
        System.out.print("Pilih kurir (nomor): ");
        int kurirIndex = scanner.nextInt() - 1;
        scanner.nextLine();

        if (kurirIndex < 0 || kurirIndex >= listKurir.size()) {
            System.out.println("Kurir tidak valid!");
            return;
        }

        System.out.println("=== Daftar Paket yang Menunggu ===");
        ArrayList<Paket> paketMenunggu = new ArrayList<>();
        for (Paket p : listPaket) {
            if (p.getStatus().equals("Menunggu Kurir")) {
                paketMenunggu.add(p);
            }
        }

        if (paketMenunggu.isEmpty()) {
            System.out.println("Tidak ada paket yang menunggu!");
            return;
        }

        for (int i = 0; i < paketMenunggu.size(); i++) {
            System.out.println((i + 1) + ". " + paketMenunggu.get(i).getNamaPenerima() + 
                             " (" + paketMenunggu.get(i).getMetodePengiriman() + ")");
        }
        System.out.print("Pilih paket (nomor): ");
        int paketIndex = scanner.nextInt() - 1;
        scanner.nextLine();

        if (paketIndex < 0 || paketIndex >= paketMenunggu.size()) {
            System.out.println("Paket tidak valid!");
            return;
        }

        listKurir.get(kurirIndex).addJob(paketMenunggu.get(paketIndex));
    }

    // Menyelesaikan paket
    public void selesaikanPaket(Scanner scanner) {
        if (listKurir.isEmpty()) {
            System.out.println("Belum ada kurir di sistem!");
            return;
        }

        System.out.println("=== Daftar Kurir ===");
        for (int i = 0; i < listKurir.size(); i++) {
            System.out.println((i + 1) + ". " + listKurir.get(i).getNamaKurir());
        }
        System.out.print("Pilih kurir (nomor): ");
        int kurirIndex = scanner.nextInt() - 1;
        scanner.nextLine();

        if (kurirIndex < 0 || kurirIndex >= listKurir.size()) {
            System.out.println("Kurir tidak valid!");
            return;
        }

        Kurir kurir = listKurir.get(kurirIndex);
        System.out.print("Masukkan nomor tracking: ");
        String noTracking = scanner.nextLine();

        kurir.paketDiterima(noTracking);
    }

    // Melihat laporan keuangan
    public void lihatLaporanKeuangan() {
        System.out.println("=== Laporan Keuangan " + namaPerusahaan + " ===");
        double totalPendapatan = 0;
        double totalGaji = 0;

        System.out.println("\n--- Pendapatan dari Paket ---");
        for (Paket paket : listPaket) {
            if (paket.getStatus().equals("Diterima")) {
                System.out.println("Paket " + paket.getNamaPenerima() + ": Rp " + (int)paket.getFee());
                totalPendapatan += paket.getFee();
            }
        }
        System.out.println("Total Pendapatan: Rp " + (int)totalPendapatan);

        System.out.println("\n--- Gaji Kurir ---");
        for (Kurir kurir : listKurir) {
            System.out.println("Kurir " + kurir.getNamaKurir() + ": Rp " + (int)kurir.getGajiPokok());
            totalGaji += kurir.getGajiPokok();
        }
        System.out.println("Total Gaji: Rp " + (int)totalGaji);

        System.out.println("\n--- Ringkasan ---");
        System.out.println("Total Pendapatan: Rp " + (int)totalPendapatan);
        System.out.println("Total Gaji: Rp " + (int)totalGaji);
        System.out.println("Keuntungan Bersih: Rp " + (int)(totalPendapatan - totalGaji));
        System.out.println();
    }

    // Menu utama
    public void start() {
        Scanner scanner = new Scanner(System.in);
        
        // ASCII Art Banner
        System.out.println(" ____             _                   _____                               ");
        System.out.println("|  _ \\           | |                 |  __|                              ");
        System.out.println("| |_) |_   _ _ __| |__   __ _ _ __   | |__  __  ___ __  _ __ ___  ___ ___ ");
        System.out.println("|  _ <| | | | '__| '_ \\ / _` | '_ \\  |  __| \\ \\/ / '_ \\| '__/ _ \\/ __/ __|");
        System.out.println("| |_) | |_| | |  | | | | (_| | | | | | |___  >  <| |_) | | |  __/\\__ \\__ \\");
        System.out.println("|____/ \\__,_|_|  |_| |_|\\__,_|_| |_| |_____|/_/\\_\\ .__/|_|  \\___||___/___/");
        System.out.println("                                                  | |                      ");
        System.out.println("                                                  |_|                      ");
        
        System.out.print("Masukan nama kamu: ");
        String namaUser = scanner.nextLine();
        System.out.println("Hallo, " + namaUser + "! Selamat datang di Burhan Express");
        System.out.println();
        
        System.out.print("Masukkan nama perusahaan: ");
        String namaPerusahaan = scanner.nextLine();
        this.namaPerusahaan = namaPerusahaan;
        System.out.println("Perusahaan " + namaPerusahaan + " berhasil dibuat!");
        System.out.println();

        boolean running = true;
        while (running) {
            System.out.println("=== MENU " + namaPerusahaan + " ===");
            System.out.println("1. Tambah Kurir");
            System.out.println("2. Tambah Paket");
            System.out.println("3. Tampilkan Semua Kurir");
            System.out.println("4. Tampilkan Semua Paket");
            System.out.println("5. Assign Paket ke Kurir");
            System.out.println("6. Selesaikan Paket");
            System.out.println("7. Lihat Laporan Keuangan");
            System.out.println("8. Keluar dari PTBurhan");
            System.out.print("Pilih menu: ");
            
            int pilihan = scanner.nextInt();
            scanner.nextLine();

            // Menggunakan if-else untuk memilih menu
            if (pilihan == 1) {
                // Menu 1: Tambah Kurir
                System.out.print("Masukkan tipe kurir (Freelance/Tetap): ");
                String tipe = scanner.nextLine().toLowerCase();
                System.out.print("Masukkan nama kurir: ");
                String namaKurir = scanner.nextLine();
                System.out.print("Masukkan kapasitas kurir: ");
                int kapasitas = scanner.nextInt();
                scanner.nextLine();

                Kurir kurir;
                if (tipe.equals("freelance")) {
                    kurir = new KurirFreelance(namaKurir, kapasitas);
                } else {
                    kurir = new KurirTetap(namaKurir, kapasitas);
                }
                tambahKurir(kurir);
                System.out.println();
                
            } else if (pilihan == 2) {
                // Menu 2: Tambah Paket
                System.out.print("Masukkan tipe paket (SameDay/NextDay): ");
                String tipePaket = scanner.nextLine().toLowerCase();
                System.out.print("Masukkan nama penerima: ");
                String namaPenerima = scanner.nextLine();

                Paket paket;
                if (tipePaket.equals("sameday")) {
                    paket = new PaketSameDay(namaPenerima);
                } else {
                    paket = new PaketNextDay(namaPenerima);
                }
                tambahPaket(paket);
                System.out.println();
                
            } else if (pilihan == 3) {
                // Menu 3: Tampilkan Semua Kurir
                tampilkanSemuaKurir();
                
            } else if (pilihan == 4) {
                // Menu 4: Tampilkan Semua Paket
                tampilkanSemuaPaket();
                
            } else if (pilihan == 5) {
                // Menu 5: Assign Paket ke Kurir
                assignPaketKeKurir(scanner);
                System.out.println();
                
            } else if (pilihan == 6) {
                // Menu 6: Selesaikan Paket
                selesaikanPaket(scanner);
                
            } else if (pilihan == 7) {
                // Menu 7: Lihat Laporan Keuangan
                lihatLaporanKeuangan();
                
            } else if (pilihan == 8) {
                // Menu 8: Keluar
                System.out.println("Terima kasih telah menggunakan " + namaPerusahaan + "!");
                running = false;
                
            } else {
                // Pilihan tidak valid
                System.out.println("Pilihan tidak valid!");
                System.out.println();
            }
        }

        scanner.close();
    }

    public static void main(String[] args) {
        PTBurhan perusahaan = new PTBurhan("");
        perusahaan.start();
    }
}