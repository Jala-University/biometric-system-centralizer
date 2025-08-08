package university.jala.biometric;

import university.jala.biometric.model.Person;
import university.jala.biometric.model.Station;
import university.jala.biometric.service.Centralizer;

/**
 * Demonstrates the biometric registration system workflow.
 */
public class App {
    public static void main(String[] args) {
        // Create stations
        Station c1 = new Station();
        Station c2 = new Station();
        Station c3 = new Station();

        // Populate stations
        c1.add(new Person("Juan", 1252, 18));
        c1.add(new Person("Raul", 2252, 18));
        c1.add(new Person("Janeth", 1587, 18));
        c1.add(new Person("Janeth", 1587, 18));  // Duplicate

        c2.add(new Person("Juan", 1252, 18));
        c2.add(new Person("Mery", 3225, 21));
        c2.add(new Person("Jenny", 2557, 18));
        c2.add(new Person("Janeth", 1587, 18));

        c3.add(new Person("Julio", 2222, 18));
        c3.add(new Person("Alex", 2558, 18));
        c3.add(new Person("Janeth", 1587, 18));
        c3.add(new Person("Julio", 2222, 18));  // Duplicate

        // Centralize data
        Centralizer cent = new Centralizer();
        cent.add(c1);
        cent.add(c2);
        cent.add(c3);

        // Display deduplicated results
        cent.iterate();
    }
}