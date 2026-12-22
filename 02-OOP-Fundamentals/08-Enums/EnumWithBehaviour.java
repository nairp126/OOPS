// Enums can have fields, constructors and methods.
public class EnumWithBehaviour {

    enum Plan {
        // Each constant calls the constructor: (monthly price, seats).
        FREE(0, 1),
        TEAM(500, 10),
        CAMPUS(2000, 100);

        private final int monthlyPrice;
        private final int seats;

        // Enum constructors are always private.
        Plan(int monthlyPrice, int seats) {
            this.monthlyPrice = monthlyPrice;
            this.seats = seats;
        }

        // True when the whole group fits on this plan.
        boolean fits(int people) {
            return people <= seats;
        }

        int price() {
            return monthlyPrice;
        }

        // Constants are checked from cheapest to most expensive.
        static Plan cheapestFor(int people) {
            for (Plan plan : values()) {
                if (plan.fits(people)) return plan;
            }
            throw new IllegalArgumentException("No plan for " + people + " people");
        }
    }

    public static void main(String[] args) {
        Plan plan = Plan.cheapestFor(7);
        System.out.println(plan + " costs " + plan.price());
    }
}
