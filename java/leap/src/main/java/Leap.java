class Leap {
/*
1. Not divisible by 4: not a leap year. Stop here; don't check anything else.
2.Divisible by 4: now check 100.
    Not divisible by 100: leap year
    Divisible by 100: now check 400
        Divisible by 400: leap year
        Not divisible by 400: not a leap year
So yes, the 100 check only matters if the year already passed the 4 check.
 */
    boolean isLeapYear(int year) {
        return year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
    }

}
