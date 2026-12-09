# Secrets: review notes and a polished version

Your solution is already the optimal one: each method is a single bitwise
operator, O(1) time and space, and all tests pass. There is no better
algorithm, only small polish.

```java
public final class Secrets {

    private Secrets() {
        // utility class: static methods only, no instances
    }

    /** Logical right shift: 0s are inserted on the left, even for negative values. */
    public static int shiftBack(int value, int amount) {
        return value >>> amount;
    }

    /** Turn ON every bit that is 1 in the mask. */
    public static int setBits(int value, int mask) {
        return value | mask;
    }

    /** Toggle every bit that is 1 in the mask. */
    public static int flipBits(int value, int mask) {
        return value ^ mask;
    }

    /** Turn OFF every bit that is 1 in the mask. */
    public static int clearBits(int value, int mask) {
        return value & ~mask;
    }
}
```

## What changed and why

- `final` class plus a private constructor: the class only holds static
  helpers, so nobody should instantiate or subclass it.
- Short Javadoc on each method, because bit tricks are hard to read at a glance.
- Fixed the double space in `value  & ~mask` and added a trailing newline.

## Things worth knowing

1. **`>>>` vs `>>`**: `>>` copies the sign bit (arithmetic shift), `>>>` fills
   with 0 (logical shift). For a negative value, `>>` stays negative and `>>>`
   becomes a large positive number. The task needed `>>>`.
2. **Shift distance is masked**: for `int`, Java uses only the low 5 bits of the
   shift amount (`amount & 31`), for `long` the low 6 bits (`& 63`).
   So `8 >>> 32 == 8` (not 0) and `8 >>> -1 == 8 >>> 31 == 0`.
   If you ever need "shift by 32 gives 0", guard it yourself.
3. **Promotion**: `byte`, `short` and `char` are promoted to `int` before a
   shift, so `(byte) -8 >>> 1` sign-extends first and gives a huge `int`.
   Mask with `& 0xFF` before shifting a byte logically.
4. **The four mask idioms**: set `v | m`, clear `v & ~m`, toggle `v ^ m`,
   test `(v & m) != 0`. A single-bit mask is `1 << n`.
5. **Useful JDK helpers**: `Integer.toBinaryString`, `Integer.bitCount`,
   `Integer.highestOneBit`, `Integer.numberOfTrailingZeros`,
   `Integer.rotateLeft/rotateRight`, and `java.util.BitSet` for large bit sets.
