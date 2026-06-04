import java.util.LinkedHashMap;
import java.util.Map;

public class Latihan3 {
    public static void main(String[] args) {
        Map<String, String> perusahaan = new LinkedHashMap<>();

        perusahaan.put("Microsoft", "Bill Gates");
        perusahaan.put("Apple", "Steven Paul Jobs");
        perusahaan.put("Linux", "Linux Benedict Torvalds");
        perusahaan.put("Facebook", "Mark Zuckerberg");
        perusahaan.put("Twitter", "Jack Dorsey");
        perusahaan.put("Instagram", "Kevin Systrom");

        int nomor = 1;
        for (Map.Entry<String, String> entry : perusahaan.entrySet()) {
            System.out.println(nomor + ". " + entry.getKey().toUpperCase() +
                               " dikembangkan oleh " + entry.getValue());
            nomor++;
        }
    }
}
