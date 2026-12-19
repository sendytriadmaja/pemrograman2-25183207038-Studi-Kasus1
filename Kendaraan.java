import java.text.NumberFormat;
import java.util.Locale;

public abstract class Kendaraan {
    private String platNomor;
    private String merk;
    private double tarifPerHari;

    public Kendaraan(String platNomor, String merk, double tarifPerHari) {
        this.platNomor = platNomor;
        this.merk = merk;
        this.tarifPerHari = tarifPerHari;
    }

    public String getPlatNomor() { return platNomor; }
    public String getMerk() { return merk; }
    public double getTarifPerHari() { return tarifPerHari; }

    public static String rupiah(double nilai) {
        return "Rp" + NumberFormat.getIntegerInstance(new Locale("id", "ID")).format(nilai);
    }

    public void tampilkanInfo(int hari) {
        System.out.println(getClass().getSimpleName() + " " + merk + " (" + platNomor + ") - "
                + hari + " hari : " + rupiah(hitungBiayaSewa(hari)));
    }

    public abstract double hitungBiayaSewa(int hari);
}
