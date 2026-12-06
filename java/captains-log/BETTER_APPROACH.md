# Captain's Log - alternative approach

Your solution in `src/main/java/` is left unchanged. It is already correct and passes every seeded test. This version is a polish, not a different algorithm.

What changes:
- The `Random` field is `final`. It is set once in the constructor and never reassigned, so say so.
- The range limits are named constants, so `1000`, `10000`, `41000.0` and `42000.0` stop being magic numbers and the inclusive/exclusive upper bound is visible at a glance.
- The array uses the short initializer `{ ... }` (no `new char[]` needed in a declaration).
- Spacing around `+` and after commas follows the usual Java style.

```java
import java.util.Random;

class CaptainsLog {

    private static final char[] PLANET_CLASSES = {'D', 'H', 'J', 'K', 'L', 'M', 'N', 'R', 'T', 'Y'};

    private static final int MIN_REGISTRY = 1000;          // inclusive
    private static final int MAX_REGISTRY_EXCL = 10_000;   // exclusive, so 9999 is the highest
    private static final double MIN_STARDATE = 41000.0;    // inclusive
    private static final double MAX_STARDATE_EXCL = 42000.0; // exclusive

    private final Random random;

    CaptainsLog(Random random) {
        this.random = random;
    }

    char randomPlanetClass() {
        return PLANET_CLASSES[random.nextInt(PLANET_CLASSES.length)];
    }

    String randomShipRegistryNumber() {
        return "NCC-" + random.nextInt(MIN_REGISTRY, MAX_REGISTRY_EXCL);
    }

    double randomStardate() {
        return random.nextDouble(MIN_STARDATE, MAX_STARDATE_EXCL);
    }
}
```

## Notes

- `nextInt(origin, bound)` and `nextDouble(origin, bound)` come from the `RandomGenerator` interface added in Java 17. On Java 8-16 the equivalents are `MIN + random.nextInt(MAX - MIN)` and `MIN + (MAX - MIN) * random.nextDouble()`. With the same seed both forms give the same numbers here.
- Always use the injected `Random`. Creating `new Random()` inside a method would ignore the seed and break the deterministic tests.
- A one-line alternative for the planet: `"DHJKLMNRTY".charAt(random.nextInt(10))`. The array is clearer about the set of values, so either is fine.
