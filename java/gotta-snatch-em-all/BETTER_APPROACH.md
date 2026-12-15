# Gotta Snatch 'Em All: review notes and a polished version

Your solution is correct and idiomatic: `HashSet` copy constructor, `Set.add`'s
boolean return, `containsAll` for the trade rule, and `flatMap` for the union.
One subtle issue: `commonCards` returns the caller's own set when the list has
a single element, because `reduce` with no identity never runs the lambda for a
one-element stream. If that input was `Set.of(...)`, the caller gets an
immutable set back; if it was mutable, later edits to the result change the
input too.

```java
import java.util.*;
import java.util.stream.Collectors;

class GottaSnatchEmAll {

    static Set<String> newCollection(List<String> cards) {
        return new HashSet<>(cards);
    }

    static boolean addCard(String card, Set<String> collection) {
        return collection.add(card); // true only if the set changed
    }

    /** Trade only if each side owns at least one card the other lacks. */
    static boolean canTrade(Set<String> mine, Set<String> theirs) {
        return !mine.containsAll(theirs) && !theirs.containsAll(mine);
    }

    /** Intersection: copy the first set once, then retainAll the rest. */
    static Set<String> commonCards(List<Set<String>> collections) {
        if (collections.isEmpty()) {
            return new HashSet<>();
        }
        Set<String> common = new HashSet<>(collections.get(0));
        for (Set<String> other : collections.subList(1, collections.size())) {
            common.retainAll(other);
            if (common.isEmpty()) {
                break; // nothing left can be common
            }
        }
        return common;
    }

    /** Union of all collections. */
    static Set<String> allCards(List<Set<String>> collections) {
        return collections.stream()
                .flatMap(Set::stream)
                .collect(Collectors.toSet());
    }
}
```

## What changed and why

- `commonCards` always returns a fresh, mutable `HashSet` (no aliasing of the
  input), copies once instead of once per pair, and stops early once the
  intersection is empty.
- Everything else is unchanged; your versions were already the idiomatic ones.

## Complexity

- `newCollection`: O(n). `addCard`: O(1) average.
- `canTrade`: O(|mine| + |theirs|) for `HashSet`s.
- `commonCards`: O(total size of all sets). `allCards`: O(total size).
