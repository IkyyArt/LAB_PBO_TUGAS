package abstrak;

public class Kotak extends BangunDatar implements Resizeable {
    private double panjang;
    private double lebar;

    public Kotak(double panjang, double lebar) {
        super(4);
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public void resize(double x) {
        panjang = panjang * x;
        lebar = lebar * x;
    }

    @Override
    public void draw() {
        System.out.println("Menggambar Kotak");
    }

    @Override
    public double getLuas() {
        return panjang * lebar;
    }

    @Override
    public double getKeliling() {
        return 2 * (panjang + lebar);
    }
}
