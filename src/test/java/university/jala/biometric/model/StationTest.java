package university.jala.biometric.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StationTest {
    @Test
    void testAddPerson() {
        Station station = new Station();
        Person p1 = new Person("Alice", 123, 30);

        assertTrue(station.add(p1));
        assertFalse(station.add(p1)); // Duplicate
        assertEquals(1, station.getRegisteredPersons().size());
    }

    @Test
    void testAddDifferentPerson() {
        Station station = new Station();
        Person p1 = new Person("Alice", 123, 30);
        Person p2 = new Person("Bob", 456, 25);

        assertTrue(station.add(p1));
        assertTrue(station.add(p2));
        assertEquals(2, station.getRegisteredPersons().size());
    }
}