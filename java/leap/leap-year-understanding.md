# Leap Year Understanding

## Why leap years exist

Earth takes about **365.2422 days** to go around the Sun.
A calendar year has **365 days** (a whole number).

If we never fixed this, the calendar would fall behind by **0.2422 days every year**,
and after a few hundred years the seasons would be in the wrong months.

Leap years fix this in **3 steps**. Each step fixes the mistake left by the step before.

---

## Step 1: Every 4 years, add a day

We lose about 0.2422 × 4 ≈ **0.97 days** every 4 years, so we add **1 full day**.

**Over 4 years:**
- Real time (Sun): 4 × 365.2422 = **1460.9688 days**
- Calendar: 365 × 4 + 1 = **1461 days**
- Difference: 1461 − 1460.9688 = **0.0312 days extra** every 4 years

That 0.0312 every 4 years is the same as **0.0078 days per year** (0.0312 ÷ 4).

We lost 0.97 but added a full 1, so we added **a little too much**.

| Years | Extra days piled up |
|---|---|
| 4 | 0.03 |
| 100 | ~0.78 (almost 1 day) |
| 128 | ~1 full day |

**Problem:** the calendar runs about **1 day ahead** every ~100 years.

---

## Step 2: Every 100 years, skip the leap day

Century years (1700, 1800, 1900, …) do **not** get a leap day.
This removes **1 day every 100 years**.

**Over 100 years:**
- Real time (Sun): 100 × 365.2422 = **36,524.22 days**
- Calendar with Step 1 only: **36,525 days** (0.78 too many)
- Calendar with Step 2: **36,524 days**
- Difference: 36,524.22 − 36,524 = **0.22 days short** every 100 years

We had 0.78 extra but removed a full 1, so we removed **too much**.

| Years | Days short |
|---|---|
| 100 | 0.22 |
| 200 | 0.44 |
| 400 | **0.88 (almost 1 day)** |

**Problem:** the calendar is about **1 day behind** every 400 years.

---

## Step 3: Every 400 years, keep the leap day anyway

Century years divisible by 400 (1600, 2000, 2400, …) **do** get a leap day.
This adds back **1 day every 400 years**.

**Over 400 years:**
- Real time (Sun): 400 × 365.2422 = **146,096.88 days**
- Calendar with Steps 1 and 2: **146,096 days** (0.88 too few)
- Calendar with Step 3: **146,097 days**
- Difference: 146,097 − 146,096.88 = **0.12 days extra** every 400 years

| Years | Extra days |
|---|---|
| 400 | 0.12 |
| 1,000 | 0.3 |
| ~3,300 | **1 day** |

Only **1 day off in about 3,300 years**, which is good enough.

---

## Summary

| Step | Rule | Result |
|---|---|---|
| 1 | Every 4 years: add a day | Too much (+1 day per ~128 yrs) |
| 2 | Every 100 years: skip it | Too little (−1 day per ~400 yrs) |
| 3 | Every 400 years: keep it anyway | Almost perfect (+1 day per ~3,300 yrs) |

In plain words:
- **Divisible by 4**: leap year
- **But if divisible by 100**: not a leap year
- **But if divisible by 400**: leap year again

The 100 rule removes the leap day, and the 400 rule gives it back.

---

## Common confusion: the 100 rule

A year divisible by 100 is the one that **loses** its leap day (not the one that gets it).

| Year | ÷ 4? | ÷ 100? | ÷ 400? | Leap? |
|---|---|---|---|---|
| 1896 | ✅ | ❌ | ❌ | ✅ Leap (normal Step 1) |
| **1900** | ✅ | ✅ | ❌ | ❌ **Not leap** (Step 2 skips it) |
| 1904 | ✅ | ❌ | ❌ | ✅ Leap (normal Step 1) |
| **2000** | ✅ | ✅ | ✅ | ✅ **Leap** (Step 3 puts it back) |

### Order of checking

1. **Not divisible by 4**: not a leap year. Stop; nothing else is checked.
2. **Divisible by 4**: now check 100.
   - Not divisible by 100: leap year
   - Divisible by 100: now check 400
     - Divisible by 400: leap year
     - Not divisible by 400: not a leap year

So **the 100 check only matters if the year already passed the 4 check.**

Note: every year divisible by 100 is **automatically** divisible by 4, because 100 = 4 × 25
(1900 ÷ 4 = 475, 2100 ÷ 4 = 525). So "divisible by 100 but not by 4" can never happen.

---

## The code

```java
return year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
```

- `year % 4 == 0` is Step 1
- `year % 100 != 0` is Step 2 (not a century year)
- `|| year % 400 == 0` is Step 3 (unless it's divisible by 400)

### How Java runs it: short-circuit evaluation

Java works through the expression **left to right** and **stops as soon as it knows the answer**.

- **`&&` (AND):** if the left side is **false**, skip the right side. The answer is already false.
- **`||` (OR):** if the left side is **true**, skip the right side. The answer is already true.
- **Parentheses `( )`** group the `||` part so it is treated as one block.

```
[ year % 4 == 0 ]  &&  [ (year % 100 != 0  ||  year % 400 == 0) ]
     Step 1                    Steps 2 and 3 together
```

### Examples

**2023**
```
2023 % 4 == 0     → false
```
`&&` stops. **false** (not leap). 100 and 400 are never checked.

**1996**
```
1996 % 4 == 0     → true   (keep going)
1996 % 100 != 0   → true
```
`||` stops. **true** (leap). 400 is never checked.

**1900**
```
1900 % 4 == 0     → true   (keep going)
1900 % 100 != 0   → false  (keep going, need the other side of ||)
1900 % 400 == 0   → false
```
**false** (not leap).

**2000**
```
2000 % 4 == 0     → true   (keep going)
2000 % 100 != 0   → false  (keep going)
2000 % 400 == 0   → true
```
**true** (leap).

### The same logic as if-statements

```java
if (year % 4 != 0)   return false;   // Step 1 fails: stop
if (year % 100 != 0) return true;    // not a century year: leap
if (year % 400 == 0) return true;    // century year divisible by 400: leap
return false;                        // century year not divisible by 400: not leap
```

The one-line version does exactly this. `&&` and `||` decide which checks to skip.
