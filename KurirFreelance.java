public class KurirFreelance extends Kurir {
    private int totalJamTerbang;

    public KurirFreelance(String nama, int kapasitas) {
        super(nama, kapasitas);
        this.totalJamTerbang = 0;
    }

    public void tambahJamTerbang(int jam) {
        this.totalJamTerbang += jam;
    }

    // Kurir freelance mendapat bonus 1% * total jam terbang
    public void hitungGaji() {
        this.gajiPokok += (this.gajiPokok * 0.01 * totalJamTerbang);
    }

    // Task 3: Override menyelesaikanPaket untuk menambahkan jam terbang
    @Override
    public void menyelesaikanPaket(Paket paket) {
        super.menyelesaikanPaket(paket);
        tambahJamTerbang(paket.getEta());
    }
}