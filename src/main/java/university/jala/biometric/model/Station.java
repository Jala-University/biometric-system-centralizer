package university.jala.biometric.model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Represents a client station that registers unique persons.
 */
public final class Station {
    private final Set<Person> registeredPersons = new HashSet<>();

    /**
     * Adds a person to the station if not duplicate.
     *
     * @param person Person to register
     * @return true if added, false if duplicate
     */
    public boolean add(Person person) {
        return registeredPersons.add(person);
    }

    /**
     * Gets an unmodifiable view of registered persons.
     *
     * @return Set of registered persons
     */
    public Set<Person> getRegisteredPersons() {
        return Collections.unmodifiableSet(registeredPersons);
    }
}