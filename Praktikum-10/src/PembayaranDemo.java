import java.util.Scanner;

public class PembayaranDemo {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah pembelian: Rp");
        double jumlah = input.nextDouble();

        MetodePembayaran[] daftar = {
                new Tunai(),
                new KartuKredit(),
                new EWallet(),
                new Tunai()
        };

        double totalTermurah = Double.MAX_VALUE;
        String metodeTermurah = "";

        System.out.println("\n=== HASIL PERBANDINGAN PEMBAYARAN ===");

        for (MetodePembayaran metode : daftar) {

            metode.prosesPembayaran(jumlah);

            double biayaAdmin = metode.hitungBiayaAdmin(jumlah);
            double cashback = 0;

            if (metode instanceof BisaCashback) {
                BisaCashback cb = (BisaCashback) metode;
                cashback = cb.hitungCashback(jumlah);
            }

            double totalAkhir = jumlah + biayaAdmin - cashback;

            System.out.printf("Cashback           : Rp%.2f%n", cashback);
            System.out.printf("Total setelah cashback: Rp%.2f%n", totalAkhir);
            System.out.println("-----------------------------------");

            if (totalAkhir < totalTermurah) {
                totalTermurah = totalAkhir;
                metodeTermurah = metode.namaMetode;
            }
        }

        System.out.println("\n=== METODE PALING MURAH ===");
        System.out.println("Metode: " + metodeTermurah);
        System.out.printf("Total  : Rp%.2f%n", totalTermurah);

        input.close();
    }
}
