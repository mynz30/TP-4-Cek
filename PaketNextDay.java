public class PaketNextDay extends Paket {
    public PaketNextDay(String nama) {
        super(nama);
        this.metodePengiriman = "NextDay";
        this.fee = 15000;
        this.eta = 24;
    }
}
