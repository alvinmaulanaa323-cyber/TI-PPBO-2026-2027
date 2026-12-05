
public class BangunDemo {
    public static void main(String[] args) {

        BangunDatar[] daftar = {
                new persegi(5),
                new persegipanjang(6, 4),
                new Lingkaran(7)
        };

        for (BangunDatar b : daftar) {
            b.tampilkanInfo();
            System.out.println("---");
        }
    }
}
