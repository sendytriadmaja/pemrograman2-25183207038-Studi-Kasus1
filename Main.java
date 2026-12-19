import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Kendaraan> daftar = new ArrayList<>();
        daftar.add(new Mobil("N 1234 AB", "Avanza", 350000, true));
        daftar.add(new Motor("N 5678 CD", "Vario", 80000));
        int[] lamaSewa = {2, 3};

        double total = 0;
        for (int i = 0; i < daftar.size(); i++) {
            daftar.get(i).tampilkanInfo(lamaSewa[i]);
            total += daftar.get(i).hitungBiayaSewa(lamaSewa[i]);
        }
        System.out.println("Total biaya sewa : " + Kendaraan.rupiah(total));
    }
}
