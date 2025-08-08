package university.jala.biometric.model;

import java.util.Objects;

/**
 * Represents a person with biometric identification details.
 */
public final class Person {
    private final String name;
    private final int id;
    private final int age;

    /**
     * Constructs a Person instance.
     *
     * @param name Full name of the person
     * @param id   Unique identification number
     * @param age  Current age in years
     */
    public Person(String name, int id, int age) {
        this.name = name;
        this.id = id;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public int getAge() {
        return age;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return id == person.id && age == person.age && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id, age);
    }

    @Override
    public String toString() {
        return "Person(\"" + name + "\", " + id + ", " + age + ")";
    }
}