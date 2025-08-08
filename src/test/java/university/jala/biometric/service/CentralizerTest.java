package university.jala.biometric.service;

import org.junit.jupiter.api.Test;
import university.jala.biometric.model.Person;
import university.jala.biometric.model.Station;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CentralizerTest {
    @Test
    void testDeduplication() {
        Station s1 = new Station();
        s1.add(new Person("A", 1, 20));
        s1.add(new Person("A", 1, 20));  // Duplicate

        Station s2 = new Station();
        s2.add(new Person("A", 1, 20));  // Cross-station duplicate
        s2.add(new Person("B", 2, 25));

        Centralizer cent = new Centralizer();
        cent.add(s1);
        cent.add(s2);

        // Use the new getter method
        assertEquals(2, cent.getCentralizedData().size());
    }
}