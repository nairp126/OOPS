// Enums: a type with a fixed set of named values.
public class EnumBasics {

    enum Day { MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY }

    // A switch on an enum must cover every value, or it will not compile.
    static String kind(Day day) {
        return switch (day) {
            case SATURDAY, SUNDAY -> "weekend";
            case MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY -> "weekday";
        };
    }

    public static void main(String[] args) {
        // values() lists the constants in the order they are declared.
        for (Day day : Day.values()) {
            System.out.println(day.ordinal() + " " + day.name() + " is a " + kind(day));
        }

        // valueOf() turns text into a constant and rejects unknown names.
        Day parsed = Day.valueOf("FRIDAY");
        System.out.println("Parsed: " + parsed);

        // Enum constants are single instances, so == is safe.
        System.out.println(parsed == Day.FRIDAY);
    }
}
