// DateTimeDemo.java — 01-Basics/05-Time
// Concept: java.time API — LocalDate, LocalTime, LocalDateTime, Duration
// Module: 01-Basics
//
// Java 8 introduced the java.time package as a modern replacement for
// the old java.util.Date and Calendar classes.  The new API is:
//   • Immutable — operations return new objects, originals are unchanged
//   • Readable — method names clearly describe what they do
//   • Thread-safe — safe to share across threads without synchronization

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DateTimeDemo {

    public static void main(String[] args) {

        // --- LocalDate: date only (no time, no timezone) ---
        LocalDate today = LocalDate.now();          // current date from the system clock
        LocalDate birthday = LocalDate.of(2000, 6, 15);  // June 15, 2000

        System.out.println("Today      : " + today);
        System.out.println("Birthday   : " + birthday);
        System.out.println("Day of week: " + today.getDayOfWeek());  // e.g. MONDAY

        // Date arithmetic — all operations return a NEW LocalDate (immutable)
        LocalDate nextWeek = today.plusDays(7);
        LocalDate lastYear = today.minusYears(1);
        System.out.println("Next week  : " + nextWeek);
        System.out.println("Last year  : " + lastYear);

        // --- LocalTime: time only (no date, no timezone) ---
        LocalTime now = LocalTime.now();            // current time
        LocalTime meeting = LocalTime.of(14, 30);  // 2:30 PM

        System.out.println("\nNow        : " + now);
        System.out.println("Meeting    : " + meeting);
        System.out.println("Before meeting? " + now.isBefore(meeting));

        // --- LocalDateTime: date + time combined ---
        LocalDateTime deadline = LocalDateTime.of(today.plusDays(3), LocalTime.of(17, 0));
        System.out.println("\nDeadline   : " + deadline);

        // --- Duration: measure elapsed time ---
        LocalDateTime start = LocalDateTime.of(2024, 1, 1, 9, 0);
        LocalDateTime end   = LocalDateTime.of(2024, 1, 1, 11, 45);
        Duration elapsed = Duration.between(start, end);
        System.out.println("\nElapsed    : " + elapsed.toHours() + "h " +
                           (elapsed.toMinutes() % 60) + "m");  // 2h 45m

        // --- Custom formatting ---
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println("Formatted  : " + deadline.format(fmt));
    }
}
