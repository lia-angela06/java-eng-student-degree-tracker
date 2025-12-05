# java-eng-student-degree-tracker
Java OOP project modeling engineering students and remaining degree hours using inheritance and abstract classes.
## Features
- `Student` is an **abstract base class** that stores:
  - `name`
  - `ID`
  - `yearAdmitted`
  - An abstract method `getRemainingHrs()` that subclasses must implement.
- `ENGRStudent` extends `Student` and:
  - Tracks Math/Science, major, and General Education hours taken.
  - Uses fixed degree requirements to compute **remaining hours**.
  - Overrides `toString()` to print a formatted summary.
- `ClientClass` is a console client that:
  - Uses `Scanner` to read student info and completed credit hours.
  - Populates an `ENGRStudent` object.
  - Outputs a human-readable report of remaining degree hours.

## Concepts Demonstrated

- Abstract classes and inheritance
- Encapsulation of fields with private members and getters/setters
- Method overriding (`toString()`, `getRemainingHrs()`)
- Console input with `Scanner`
- Simple domain modeling (degree requirements)

## How to Run

From the `src` directory:

```bash
javac Student.java ENGRStudent.java ClientClass.java
java ClientClass
