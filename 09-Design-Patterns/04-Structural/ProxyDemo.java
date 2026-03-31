// ProxyDemo.java — 09-Design-Patterns/04-Structural
// Concept: Proxy pattern — control access to an object
// Module: 09-Design-Patterns
//
// A Proxy provides a surrogate or placeholder for another object.
// Common proxy types:
//   Virtual proxy  — lazy initialization (create expensive object only when needed)
//   Protection proxy — access control (check permissions before delegating)
//   Caching proxy  — cache results to avoid repeated expensive calls

import java.util.HashMap;
import java.util.Map;

public class ProxyDemo {

    // Subject interface — both the real object and proxy implement this
    interface ImageLoader {
        void display(String filename);
    }

    // Real subject — expensive to create (simulates loading from disk)
    static class RealImageLoader implements ImageLoader {
        private final String filename;

        RealImageLoader(String filename) {
            this.filename = filename;
            System.out.println("  [RealImageLoader] Loading " + filename + " from disk...");
            // Simulate slow disk I/O
            try { Thread.sleep(100); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }

        @Override
        public void display(String filename) {
            System.out.println("  [RealImageLoader] Displaying " + filename);
        }
    }

    // Virtual + Caching proxy — lazy init + cache
    static class CachingImageProxy implements ImageLoader {
        private final Map<String, RealImageLoader> cache = new HashMap<>();

        @Override
        public void display(String filename) {
            // Only create the real loader if not already cached
            RealImageLoader loader = cache.computeIfAbsent(filename, RealImageLoader::new);
            loader.display(filename);
        }
    }

    // Protection proxy — checks permissions before delegating
    static class ProtectedImageProxy implements ImageLoader {
        private final ImageLoader real;
        private final String userRole;

        ProtectedImageProxy(ImageLoader real, String userRole) {
            this.real = real;
            this.userRole = userRole;
        }

        @Override
        public void display(String filename) {
            if (!userRole.equals("admin") && filename.startsWith("confidential")) {
                System.out.println("  [ProtectedProxy] Access denied for role: " + userRole);
                return;
            }
            real.display(filename);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Caching Proxy ===");
        ImageLoader proxy = new CachingImageProxy();
        proxy.display("photo.jpg");   // loads from disk
        proxy.display("photo.jpg");   // served from cache (no disk load)
        proxy.display("banner.png");  // loads from disk

        System.out.println("\n=== Protection Proxy ===");
        ImageLoader real = new RealImageLoader("confidential-report.pdf");
        ImageLoader adminProxy = new ProtectedImageProxy(real, "admin");
        ImageLoader userProxy  = new ProtectedImageProxy(real, "user");

        adminProxy.display("confidential-report.pdf");  // allowed
        userProxy.display("confidential-report.pdf");   // denied
    }
}
