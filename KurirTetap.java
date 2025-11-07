public class KurirTetap extends Kurir {
    public KurirTetap(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    // Task 5: Gaji berdasarkan tipe paket
    @Override
    public void hitungGaji(Paket p) {
        if (p instanceof PaketSameDay) {
            gajiPokok += 27000;
        } else if (p instanceof PaketNextDay) {
            gajiPokok += 25500;
        }
    }
}