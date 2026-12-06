# Tim from Marketing - alternative approach

Your solution in `src/main/java/` is left unchanged. It is already correct. This version only names the two pieces and uppercases with a fixed locale.

What changes:
- `prefix` and `dept` are named, so the return line reads like the badge format.
- `toUpperCase(Locale.ROOT)` gives the same result on every machine (the no-argument version follows the default locale, e.g. Turkish dotted İ).

```java
import java.util.Locale;

class Badge {
    public String print(Integer id, String name, String department) {
        String prefix = id == null ? "" : "[%d] - ".formatted(id);
        String dept = department == null ? "OWNER" : department.toUpperCase(Locale.ROOT);
        return prefix + name + " - " + dept;
    }
}
```
