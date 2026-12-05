
public abstract class MetodePembayaran {

    protected String namaMetode;

    public MetodePembayaran(String namaMetode) {
        this.namaMetode = namaMetode;
    }

    public abstract double hitungBiayaAdmin(double jumlah);

    public void prosesPembayaran(double jumlah) {
        double biayaAdmin = hitungBiayaAdmin(jumlah);

        System.out.println("Metode Pembayaran : " + namaMetode);
        System.out.printf("Jumlah Pembelian  : Rp%.2f%n", jumlah);
        System.out.printf("Biaya Admin       : Rp%.2f%n", biayaAdmin);
        System.out.printf("Total Pembayaran  : Rp%.2f%n",
                jumlah + biayaAdmin);
    }
}
