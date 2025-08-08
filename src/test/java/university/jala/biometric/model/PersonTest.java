package university.jala.biometric.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonTest {
    @Test
    void testEquality() {
        Person p1 = new Person("Alice", 123, 30);
        Person p2 = new Person("Alice", 123, 30);
        assertEquals(p1, p2);
    }

    @Test
    void testInequality() {
        Person p1 = new Person("Alice", 123, 30);
        Person p2 = new Person("Bob", 456, 25);
        assertNotEquals(p1, p2);
    }

    @Test
    void testHashCodeConsistency() {
        Person p = new Person("Alice", 123, 30);
        assertEquals(p.hashCode(), p.hashCode());
    }
}