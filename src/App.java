import java.nio.file.*;
import java.util.*;

public class App {

    public static void main(String[] args) {

        try {

            // ===== 1. TVÄTTA BILJETTLISTAN =====
            String eposter = Files.readString(Path.of("src/epost.txt"));

            String[] eposter_arr = eposter.split(System.lineSeparator());

            System.out.println("Antal eposter innan rensning: " + eposter_arr.length);

            Set<String> unikaGaster = new HashSet<>(Arrays.asList(eposter_arr));

            System.out.println("Antal eposter efter rensning: " + unikaGaster.size());


            // ===== 2. SÄKERHETSKONTROLL =====
            String bannText = Files.readString(Path.of("src/bannlysta.txt"));

            String[] bann_arr = bannText.split(System.lineSeparator());

            Set<String> bannlysta_set = new HashSet<>(Arrays.asList(bann_arr));

            Scanner sc = new Scanner(System.in);

            System.out.print("\nSkriv en e-post att kontrollera: ");
            String email = sc.nextLine();

            if (bannlysta_set.contains(email)) {
                System.out.println("Denna person är bannlyst!");
            } else {
                System.out.println("Personen får komma in.");
            }

            sc.close();

            // ===== 3. VIP & VOLONTÄRER =====
            String vipText = Files.readString(Path.of("src/vips.txt"));
            String[] vip_arr = vipText.split(System.lineSeparator());
            Set<String> vips = new HashSet<>(Arrays.asList(vip_arr));

            String volText = Files.readString(Path.of("src/volontärer.txt"));
            String[] vol_arr = volText.split(System.lineSeparator());
            Set<String> volontarer = new HashSet<>(Arrays.asList(vol_arr));


            // SUPERVOLONTÄRER (SNITTET)
            Set<String> superVolontarer = new HashSet<>(volontarer);

            superVolontarer.retainAll(vips);

            System.out.println("\nSuperVolontärer:");
            for (String s : superVolontarer) {
                System.out.println(s);
            }


            // UNION (VIP + VOLONTÄRER)
            Set<String> alla = new HashSet<>(vips);

            alla.addAll(volontarer);

            System.out.println("\nVIP + Volontärer:");
            for (String s : alla) {
                System.out.println(s);
            }

        } catch (Exception e) {

            System.out.println("Fel: " + e.getMessage());

        }
    }
}
