import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;

// EnumSet and EnumMap: fast, compact collections made for enum keys.
public class EnumCollections {

    enum Permission { READ, WRITE, DELETE, SHARE }

    public static void main(String[] args) {
        // A set of flags, clearer than several booleans.
        EnumSet<Permission> editor = EnumSet.of(Permission.READ, Permission.WRITE);
        EnumSet<Permission> missing = EnumSet.complementOf(editor);

        System.out.println("Editor has: " + editor);
        System.out.println("Editor lacks: " + missing);

        // A map that keeps the enum's declaration order.
        Map<Permission, String> help = new EnumMap<>(Permission.class);
        help.put(Permission.WRITE, "Change files");
        help.put(Permission.READ, "Open files");

        help.forEach((permission, text) -> System.out.println(permission + ": " + text));
    }
}
