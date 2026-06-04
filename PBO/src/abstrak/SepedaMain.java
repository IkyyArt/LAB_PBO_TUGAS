package abstrak;

public class SepedaMain {
    public static void main(String[] args) {
        Sepeda s1 = new Sepeda();
        s1.setMerk("Polygon");
        s1.setModel("Sport");
        s1.setAuto(true);
        s1.nyalakan();
        s1.jenis();

        System.out.println();

        Sepeda s2 = new Sepeda();
        s2.setMerk("Federal");
        s2.setModel("Classic");
        s2.setAuto(false);
        s2.nyalakan();
        s2.jenis();
    }
}
