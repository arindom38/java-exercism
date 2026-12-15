# Beauty Salon Regulars: review notes and a polished version

Your solution is already the idiomatic one: every method is a single
`TemporalAdjusters` call, and `precedingWorkday()` is reused for both
`bookkeepingDay` and `payday`, which is exactly what task 5 asks for.
All the README examples produce the expected dates. Only small polish below.

```java
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.YearMonth;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;

class SalonCalendar {

    /** Saturday/Sunday move back to Friday; weekdays stay put. Built once. */
    private static final TemporalAdjuster PRECEDING_WORKDAY =
            TemporalAdjusters.ofDateAdjuster(date -> switch (date.getDayOfWeek()) {
                case SATURDAY -> date.minusDays(1);
                case SUNDAY -> date.minusDays(2);
                default -> date;
            });

    public LocalDate standingAppointment(int year, Month month, int occurrence, DayOfWeek day) {
        return LocalDate.of(year, month, 1)
                .with(TemporalAdjusters.dayOfWeekInMonth(occurrence, day));
    }

    public LocalDate lastAppointment(int year, Month month, DayOfWeek day) {
        return LocalDate.of(year, month, 1).with(TemporalAdjusters.lastInMonth(day));
    }

    public LocalDate nextAvailable(LocalDate from, DayOfWeek day) {
        return from.with(TemporalAdjusters.nextOrSame(day));
    }

    public LocalDate bookkeepingDay(int year, Month month) {
        return YearMonth.of(year, month).atEndOfMonth().with(PRECEDING_WORKDAY);
    }

    public LocalDate payday(int year, Month month) {
        return LocalDate.of(year, month, 15).with(PRECEDING_WORKDAY);
    }

    public TemporalAdjuster precedingWorkday() {
        return PRECEDING_WORKDAY;
    }
}
```

## What changed and why

- `TemporalAdjusters.ofDateAdjuster(UnaryOperator<LocalDate>)` lets the adjuster
  work with `LocalDate` directly instead of the raw `Temporal` interface, so you
  get `getDayOfWeek()` and `minusDays()` with no casting or `DayOfWeek.from`.
- A switch expression makes the weekend rule explicit (Sat -1, Sun -2).
  Your `previous(FRIDAY)` version is equally correct.
- The adjuster is stateless, so it can be a `static final` constant instead of a
  new lambda per call.
- `YearMonth.atEndOfMonth()` reads more directly than
  "first of month, then lastDayOfMonth()".

## Edge cases to know

- `dayOfWeekInMonth(5, day)` in a month with only four such days rolls into the
  next month. `dayOfWeekInMonth(0, ...)` gives the last one of the previous month,
  and negative values count from the end. Validate `occurrence` if that matters.

## Complexity

All methods are O(1).
