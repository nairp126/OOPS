import java.util.List;

// SOLID, part 2: Liskov Substitution.
// A subtype must work anywhere its parent type is expected.
public class LiskovSubstitution {

    // A tempting mistake is Bird.fly(), then Penguin throws an exception.
    // Instead, only promise what every subtype can really do.
    interface Bird {
        String name();
        String move();
    }

    // Flying is a separate capability, not something every bird has.
    interface FlyingBird extends Bird {
        int cruisingAltitude();
    }

    static class Sparrow implements FlyingBird {
        public String name() { return "Sparrow"; }
        public String move() { return "flies"; }
        public int cruisingAltitude() { return 100; }
    }

    static class Penguin implements Bird {
        public String name() { return "Penguin"; }
        public String move() { return "swims"; }
    }

    public static void main(String[] args) {
        // Every Bird is safe to use here: no surprises and no exceptions.
        List<Bird> birds = List.of(new Sparrow(), new Penguin());
        for (Bird bird : birds) {
            System.out.println(bird.name() + " " + bird.move());
        }

        // Code that needs altitude asks for a FlyingBird explicitly.
        FlyingBird flyer = new Sparrow();
        System.out.println(flyer.name() + " cruises at " + flyer.cruisingAltitude() + " m");
    }
}
