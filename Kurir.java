public class Kurir {
    protected String namaKurir;
    protected double gajiPokok;
    protected int countPaket;
    protected Paket[] listPaket;

    public Kurir(String nama, int kapasitas) {
        this.namaKurir = nama;
        this.gajiPokok = 0;
        this.countPaket = 0;
        this.listPaket = new Paket[kapasitas];
    }

    // Getter
    public String getNamaKurir() { 
        return namaKurir; 
    }
    public double getGajiPokok() { 
        return gajiPokok; 
    }
    public int getCountPaket() { 
        return countPaket; 
    }
    public int getKapasitas() { 
        return listPaket.length; 
    }

    // Menambahkan paket ke listPaket
    public void addJob(Paket paket) {
        if (countPaket < listPaket.length) {
            listPaket[countPaket] = paket;
            countPaket++;
            paket.ubahStatus("Dikirim oleh Kurir " + namaKurir);
            System.out.println("Paket telah diambil oleh Kurir " + namaKurir);
        } else {
            System.out.println("Kapasitas kurir " + namaKurir + " sudah penuh");
            System.out.println("Paket telah diambil oleh kurir lain!");
        }
    }

    // Menampilkan detail kurir
    public void detailKurir() {
        System.out.println("=== Info Kurir ===");
        System.out.println("Nama Kurir: " + namaKurir);
        System.out.println("Gaji Kurir: " + gajiPokok);
        System.out.println("Kapasitas Kurir: " + countPaket + " dari " + listPaket.length + " paket");
        System.out.println();
    }
}
