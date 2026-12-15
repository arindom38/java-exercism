# International Calling Connoisseur: review notes and a polished version

Your solution passes the tests. Things worth fixing:

1. **Unused imports**: `IntStream` and `Stream` are never used.
2. **Program to the interface**: declare the field as `Map<Integer, String>`,
   not `HashMap<Integer, String>`.
3. **Leaking internal state**: `getCodes()` returns the live map, so a caller
   can `clear()` or `put()` and bypass your duplicate rules. Return a read-only
   view (`Collections.unmodifiableMap`) or a copy (`Map.copyOf`).
4. **Silent overwrite in `updateCountryDialingCode`**: if the new code already
   belongs to another country, `put` replaces that country without warning.
   With `{1=A, 2=B}`, `updateCountryDialingCode(2, "A")` leaves `{2=A}` and
   B is gone. The tests don't cover it, but a guard is cheap.
5. **Reverse lookups are O(n)**: `containsValue` and the stream in
   `findDialingCode` scan every entry. For this exercise that's fine; if
   reverse lookups were frequent, keep a second `Map<String, Integer>`.

```java
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class DialingCodes {

    private final Map<Integer, String> codes = new HashMap<>();

    public Map<Integer, String> getCodes() {
        return Collections.unmodifiableMap(codes);
    }

    public void setDialingCode(Integer code, String country) {
        codes.put(code, country);
    }

    public String getCountry(Integer code) {
        return codes.get(code);
    }

    public void addNewDialingCode(Integer code, String country) {
        if (!codes.containsValue(country)) {
            codes.putIfAbsent(code, country); // no-op if the code exists
        }
    }

    public Integer findDialingCode(String country) {
        return codes.entrySet().stream()
                .filter(e -> country.equals(e.getValue()))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }

    public void updateCountryDialingCode(Integer code, String country) {
        Integer oldCode = findDialingCode(country);
        if (oldCode == null || codes.containsKey(code) && !code.equals(oldCode)) {
            return; // unknown country, or new code is taken by someone else
        }
        codes.remove(oldCode);
        codes.put(code, country);
    }
}
```

## Notes

- `putIfAbsent` expresses "add only if the key is missing" in one call.
- `country.equals(e.getValue())` won't throw if a stored value is `null`
  (`Objects.equals` works too).
- If you choose the guard in `updateCountryDialingCode`, say so in a comment:
  the spec doesn't define what happens on a clash, so it's a design decision.

## Complexity

- `get`/`set`/`getCountry`: O(1) average.
- `addNewDialingCode`, `findDialingCode`, `updateCountryDialingCode`: O(n)
  because of the value scan; O(1) with a second reverse map.
