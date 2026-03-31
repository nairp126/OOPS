// SerializationDemo.java — 03-Advanced-Concepts/03-Serialization
// Concept: Serializable interface, ObjectOutputStream, ObjectInputStream
// Module: 03-Advanced-Concepts
//
// Serialization converts a Java object into a byte stream so it can be:
//   • Saved to a file (persistence)
//   • Sent over a network
//   • Stored in a database as a BLOB
// Deserialization is the reverse — bytes back to an object.

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SerializationDemo {

    // Must implement Serializable to be serializable
    // serialVersionUID helps detect class version mismatches during deserialization
    static class Student implements Serializable {
        private static final long serialVersionUID = 1L;

        private String name;
        private int grade;
        private transient String password;  // transient = NOT serialized (sensitive data)

        Student(String name, int grade, String password) {
            this.name = name;
            this.grade = grade;
            this.password = password;
        }

        @Override
        public String toString() {
            return "Student{name='" + name + "', grade=" + grade +
                   ", password=" + (password == null ? "null (transient)" : password) + "}";
        }
    }

    public static void main(String[] args) {
        String filename = "students.ser";  // .ser is the conventional extension

        // --- Serialize: write objects to file ---
        List<Student> students = new ArrayList<>();
        students.add(new Student("Alice", 95, "secret1"));
        students.add(new Student("Bob",   82, "secret2"));
        students.add(new Student("Carol", 91, "secret3"));

        // ObjectOutputStream wraps a FileOutputStream to write Java objects
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(students);  // serialize the entire list as one object
            System.out.println("Serialized " + students.size() + " students to " + filename);
        } catch (IOException e) {
            System.err.println("Serialization failed: " + e.getMessage());
            return;
        }

        // --- Deserialize: read objects back from file ---
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            // Cast is required — readObject() returns Object
            @SuppressWarnings("unchecked")
            List<Student> loaded = (List<Student>) ois.readObject();

            System.out.println("\nDeserialized " + loaded.size() + " students:");
            for (Student s : loaded) {
                System.out.println("  " + s);
                // Note: password is null because it was marked transient
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Deserialization failed: " + e.getMessage());
        }

        // Clean up the .ser file
        new File(filename).delete();
    }
}
