package university.jala.biometric.service;

import university.jala.biometric.model.Person;
import university.jala.biometric.model.Station;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Central station that aggregates and deduplicates data from client stations.
 */
public final class Centralizer {
    private final Set<Person> centralizedData = new HashSet<>();

    /**
     * Aggregates data from a client station.
     *
     * @param station Client station to import data from
     */
    public void add(Station station) {
        centralizedData.addAll(station.getRegisteredPersons());
    }

    /**
     * Prints all unique persons in the central database.
     */
    public void iterate() {
        centralizedData.forEach(System.out::println);
    }

    Set<Person> getCentralizedData() {
        return Collections.unmodifiableSet(centralizedData);
    }
}