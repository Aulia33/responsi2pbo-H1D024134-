import java.util.Arrays;

public class analisisMesin {
    public static void main(String[] args) {

        System.out.println("=== DATA MESIN MEGATECH ===");

        defaultMesin[] mesin = {
                new mesinMotor("Honda Supra X", 125, "Bebek"),
                new mesinTraktor("Kubota MX5200", 520, 5.0),
                new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70),
                new mesinMotor("Yamaha R25", 250, "Sport"),
                new mesinTraktorListrik("Volta FarmX", 200, 3.5, 80)
        };

        // Menampilkan info setiap mesin
        for (defaultMesin m : mesin) {
            m.tampilInfo();
            System.out.println("Kategori: " + m.kategoriMesin());
            System.out.println("Performa: " + m.nilaiPerforma());
            System.out.println();
        }

        // === SUARA MESIN ===
        System.out.println("\n=== SUARA MESIN ===");
        for (defaultMesin m : mesin) {
            if (m instanceof mesinMotor) {
                ((mesinMotor) m).suaraMesin();
            } else if (m instanceof mesinTraktor) {
                if (m instanceof mesinTraktorListrik) {
                    ((mesinTraktorListrik) m).suaraMesin();
                } else {
                    ((mesinTraktor) m).suaraMesin();
                }
            }
        }

        // Mencari performa tertinggi
        defaultMesin terbaik = mesin[0];
        for (defaultMesin m : mesin) {
            if (m.nilaiPerforma() > terbaik.nilaiPerforma()) {
                terbaik = m;
            }
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");
        System.out.println(terbaik.namaMesin + " → " + terbaik.nilaiPerforma());

        // Sorting descending berdasarkan performa
        Arrays.sort(mesin, (a, b) -> Double.compare(b.nilaiPerforma(), a.nilaiPerforma()));

        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");
        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + ". " + mesin[i].namaMesin + " → " + mesin[i].nilaiPerforma());
        }
    }
}
