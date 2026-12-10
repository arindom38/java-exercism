import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class DialingCodes {
    private final HashMap<Integer, String> codesMap = new HashMap<>();

    public Map<Integer, String> getCodes() {
        return codesMap;
    }

    public void setDialingCode(Integer code, String country) {
        codesMap.put(code, country);
    }

    public String getCountry(Integer code) {
        return codesMap.get(code);
    }

    public void addNewDialingCode(Integer code, String country) {
        if (!codesMap.containsKey(code) && !codesMap.containsValue(country)) {
            codesMap.put(code, country);
        }
    }

    public Integer findDialingCode(String country) {
        return codesMap.entrySet().stream()
                .filter(e -> e.getValue().equals(country))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }

    public void updateCountryDialingCode(Integer code, String country) {
        Integer oldCode = findDialingCode(country);
        if (oldCode != null) {
            codesMap.remove(oldCode);
            codesMap.put(code, country);
        }
    }
}
