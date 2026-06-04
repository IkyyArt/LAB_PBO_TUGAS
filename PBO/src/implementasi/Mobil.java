package implementasi;

import abstrak.Kendaraan;

public class Mobil extends Kendaraan implements BisaDisetir {
    @Override
    public void belokKiri(int derajat) {
        System.out.println("Belok kiri " + derajat + " derajat");
    }

    @Override
    public void belokKanan(int derajat) {
        System.out.println("Belok kanan " + derajat + " derajat");
    }

    @Override
    public void nyalakan() {
        System.out.println("Mobil dinyalakan");
    }
}
