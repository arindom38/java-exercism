# Booking Up For Beauty: a better approach

Your solution passes the tests on an English (US) JVM. The improvements below are about
robustness (locale) and idiom (reusable formatters).

```java
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

class AppointmentScheduler {

    // DateTimeFormatter is immutable and thread-safe: build it once, reuse it.
    private static final DateTimeFormatter INPUT =
            DateTimeFormatter.ofPattern("M/d/yyyy H:mm:ss");

    // Text fields (EEEE, MMMM, a) depend on the locale, so pin it.
    private static final DateTimeFormatter DESCRIPTION =
            DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy, 'at' h:mm a.", Locale.ENGLISH);

    public LocalDateTime schedule(String appointmentDateDescription) {
        return LocalDateTime.parse(appointmentDateDescription, INPUT);
    }

    public boolean hasPassed(LocalDateTime appointmentDate) {
        return appointmentDate.isBefore(LocalDateTime.now());
    }

    public boolean isAfternoonAppointment(LocalDateTime appointmentDate) {
        int hour = appointmentDate.getHour();
        return hour >= 12 && hour < 18;
    }

    public String getDescription(LocalDateTime appointmentDate) {
        return "You have an appointment on " + appointmentDate.format(DESCRIPTION);
    }

    public LocalDate getAnniversaryDate() {
        return LocalDate.now().withMonth(9).withDayOfMonth(15);
        // or: Year.now().atMonthDay(MonthDay.of(9, 15))
    }
}
```

## Why

1. **Locale.** `ofPattern(String)` uses the JVM default locale. Verified on JDK 21:
   `en-IN` prints `3:00 pm` (lowercase) and `de-DE` prints `Freitag, März`, so the test fails
   on those machines. Pass `Locale.ENGLISH` (or `Locale.US`) whenever a pattern has text fields.
2. **Formatter as a constant.** Unlike the old `SimpleDateFormat`, `DateTimeFormatter` is immutable
   and thread-safe, so a `private static final` field is the idiomatic home for it.
3. **`H` vs `HH` when parsing.** `HH` demands exactly two digits; `H` accepts `9:05:00` and `09:05:00`.
   The input already uses lenient `M/d`, so `H` matches that intent.
4. **`date.format(f)` vs `f.format(date)`.** Both work; `date.format(...)` reads as "format this date"
   and mirrors `LocalDateTime.parse(text, f)`.
5. **Clock for testability (beyond the exercise).** `LocalDateTime.now()` makes `hasPassed` hard to
   unit-test. In real code inject a `java.time.Clock` and call `LocalDateTime.now(clock)`.

Complexity: every method is O(1) time and space.
