public class Kurir {
    protected String namaKurir;
    protected double gajiPokok;
    protected int countPaket;
    protected Paket[] listPaket;
    protected int kapasitas;

    public Kurir(String nama, int kapasitas) {
        this.namaKurir = nama;
        this.kapasitas = kapasitas;
        this.gajiPokok = 0;
        this.countPaket = 0;
        this.listPaket = new Paket[kapasitas];
    }

    public void detailKurir() {
        System.out.println("=== Info Kurir ===");
        System.out.println("Nama Kurir: " + namaKurir);
        System.out.println("Gaji Kurir: " + gajiPokok);
        System.out.println("Kapasitas Kurir: " + kapasitas + " paket");
        System.out.println();
    }
}
