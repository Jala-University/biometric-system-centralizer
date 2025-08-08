# Biometric System Centralizer

Centralizes biometric registration data from multiple stations while eliminating duplicates.

## Features
- Client stations register unique persons locally
- Central station aggregates all registrations
- Automatic deduplication across stations
- Simple API with 3 core classes

## Class Diagram
```mermaid
classDiagram
    class Person {
        -String name
        -int id
        -int age
        +equals()
        +hashCode()
    }
    
    class Station {
        -Set<Person> registeredPersons
        +add(Person)
        +getRegisteredPersons()
    }
    
    class Centralizer {
        -Set<Person> centralizedData
        +add(Station)
        +iterate()
    }
    
    Station "1" -- "*" Person : contains
    Centralizer "1" -- "*" Station : aggregates
```

## Usage
```java
// Create stations
Station station1 = new Station();
station1.add(new Person("Alice", 101, 30));

// Centralize data
Centralizer centralizer = new Centralizer();
centralizer.add(station1);

// Display results
centralizer.iterate();
```

## Building
```bash
mvn clean package
java -jar target/biometric-system-centralizer-1.0.0.jar
```

## Testing
```bash
mvn test
```

## License
MIT License - See [LICENSE](LICENSE)