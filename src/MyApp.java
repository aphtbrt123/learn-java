import java.util.HashMap;
import java.util.Map;

public class MyApp {
    public static void main(String[] args) {
        Map<String, String> negara = new HashMap<>();
        negara.put("Jakarta","Indonesia");
        negara.put("Los Angeles","Amerika");
        negara.put("Penang","Malaysia");

        negara.replace("Jakarta", "Bandung");
        System.out.println(negara.get("Jakarta"));

    }
}
