# Gym Front Desk: review notes and a polished version

Your solution is correct and uses the right type for each job: `Period` for
date-based amounts (years/months/days), `Duration` for time-based amounts, and
`ChronoUnit.DAYS.between` for a plain day count. `toMinutesPart()` is the right
call for the receipt (minutes within the hour, not total minutes).

```java
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;

class FrontDesk {

    public LocalDate membershipEnd(LocalDate start, int months) {
        return start.plusMonths(months); // clamps 31 Jan + 1 month to 28/29 Feb
    }

    public Period membershipLength(LocalDate start, LocalDate end) {
        return Period.between(start, end);
    }

    public long daysLeft(LocalDate today, LocalDate end) {
        return Math.max(0, ChronoUnit.DAYS.between(today, end));
    }

    public Duration visitDuration(LocalDateTime checkIn, LocalDateTime checkOut) {
        return Duration.between(checkIn, checkOut);
    }

    public String formatVisit(Duration visit) {
        return "%dh %02dm".formatted(visit.toHours(), visit.toMinutesPart());
    }
}
```

## What changed and why

- `start.plusMonths(months)` says the same thing as
  `start.plus(Period.ofMonths(months))` without building a `Period`.
- `String.formatted` (Java 15+) is the instance-method form of `String.format`.
- That's it: the logic was already right.

## Gotchas worth remembering

- `Period.between(a, b).getDays()` is only the days *part* (15 in `P1Y2M15D`),
  not the total number of days. Use `ChronoUnit.DAYS.between` for totals.
- `Duration.toMinutes()` is total minutes (95), `toMinutesPart()` is 0-59 (35).
- A negative `Duration` (check-out before check-in) formats as `0h -30m`.
  If that can happen, reject it or use `visit.abs()`.
- `Duration.between` on two `LocalDate`s throws, because `LocalDate` has no
  seconds; use `Period` or `ChronoUnit.DAYS` for dates.

## Complexity

All methods are O(1).
