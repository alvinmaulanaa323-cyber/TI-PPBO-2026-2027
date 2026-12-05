public class Elang extends Hewan implements BisaTerbang{

    public Elang(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(nama + ": Kwaaar!");
    }

    @Override
    public void terbang() {
        System.out.println(nama + ": terbang tinggi di atas awan");

    }
}
