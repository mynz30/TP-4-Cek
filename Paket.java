import java.util.UUID;

public class Paket {
    protected String noTracking;
    protected String namaPenerima;
    protected String metodePengiriman;
    protected String status;
    protected double fee;
    protected int eta;

    public Paket(String nama) {
        this.namaPenerima = nama;
        this.noTracking = UUID.randomUUID().toString();
        this.status = "Menunggu Kurir";
    }

    public void detailPaket() {
        System.out.println("=== Info Paket ===");
        System.out.println("Nomor Tracking: " + noTracking);
        System.out.println("Nama Penerima: " + namaPenerima);
        System.out.println("Metode Pengiriman: " + metodePengiriman);
        System.out.println("Status Paket: " + status);
        System.out.println();
    }
}
