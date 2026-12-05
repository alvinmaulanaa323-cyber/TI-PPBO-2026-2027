
public class EWallet extends MetodePembayaran implements BisaCashback {

    public EWallet() {
        super("E-Wallet");
    }

    @Override
    public double hitungBiayaAdmin(double jumlah) {
        return 1000;
    }

    @Override
    public double hitungCashback(double jumlah) {
        return Math.min(jumlah * 0.05, 20000);
    }
}
