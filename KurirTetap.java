public class KurirTetap extends Kurir {
    public KurirTetap(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    // Kurir tetap mendapat bonus 75% dari gaji pokok
    public void hitungGaji() {
        this.gajiPokok += this.gajiPokok * 0.75;
    }
}
