public class Bebek extends Hewan
        implements BisaTerbang, BisaBerenang {

    public Bebek(String nama) {
        super(nama);

    }

    @Override
    public void bersuara() {
        System.out.println(nama+ ": Kwek Kwek!");
    }

    @Override
    public void terbang() {
        System.out.println(nama+ ": Terbang Rendah");
    }

    @Override
    public void berenang(){
        System.out.println(nama+ ": Berenang Di Kolam");
    }
    }
