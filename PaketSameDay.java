public class PaketSameDay extends Paket {
    public PaketSameDay(String nama) {
        super(nama);
        this.metodePengiriman = "SameDay";
        this.fee = 25000;
        this.eta = 8;
    }
}
