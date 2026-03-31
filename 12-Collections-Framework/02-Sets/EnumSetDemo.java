// EnumSetDemo.java — 12-Collections-Framework/02-Sets
// Concept: EnumSet — a highly efficient Set implementation for enum types
// Module: 12-Collections-Framework
//
// EnumSet is a specialized Set for enum values.
// Internally it uses a bit vector — each enum constant maps to one bit.
// This makes it extremely fast (O(1) for all operations) and memory-efficient.
// Always prefer EnumSet over HashSet when working with enum values.

import java.util.EnumSet;
import java.util.Set;

public class EnumSetDemo {

    enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }

    enum Permission { READ, WRITE, EXECUTE, DELETE, ADMIN }

    public static void main(String[] args) {

        // --- Creating EnumSets ---
        EnumSet<Day> weekdays = EnumSet.range(Day.MON, Day.FRI);  // MON through FRI
        EnumSet<Day> weekend  = EnumSet.of(Day.SAT, Day.SUN);
        EnumSet<Day> allDays  = EnumSet.allOf(Day.class);
        EnumSet<Day> noDays   = EnumSet.noneOf(Day.class);

        System.out.println("Weekdays: " + weekdays);
        System.out.println("Weekend : " + weekend);
        System.out.println("All days: " + allDays);

        // --- Complement ---
        EnumSet<Day> notWeekdays = EnumSet.complementOf(weekdays);  // SAT, SUN
        System.out.println("Not weekdays: " + notWeekdays);

        // --- Permission flags (classic EnumSet use case) ---
        EnumSet<Permission> adminPerms = EnumSet.allOf(Permission.class);
        EnumSet<Permission> userPerms  = EnumSet.of(Permission.READ, Permission.WRITE);
        EnumSet<Permission> guestPerms = EnumSet.of(Permission.READ);

        System.out.println("\nAdmin permissions : " + adminPerms);
        System.out.println("User permissions  : " + userPerms);
        System.out.println("Guest permissions : " + guestPerms);

        // Check if a user has a specific permission
        System.out.println("\nUser can DELETE? " + userPerms.contains(Permission.DELETE));
        System.out.println("Admin can DELETE? " + adminPerms.contains(Permission.DELETE));

        // --- EnumSet is a Set — works with all Set operations ---
        Set<Day> meetingDays = EnumSet.of(Day.MON, Day.WED, Day.FRI);
        meetingDays.forEach(d -> System.out.println("Meeting on: " + d));
    }
}
