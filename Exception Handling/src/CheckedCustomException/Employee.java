package CheckedCustomException;

public class Employee {

    String Name;
    int Age;

    Employee(String Name, int Age) throws InvalidAgeException {

        this.Name = Name;

        if (Age >= 18) {

            this.Age = Age;
            System.out.println("Employee data registered");

        }
        else {

            throw new InvalidAgeException(
                "Registration failed, Candidate must be at least 18 years"
            );

        }
    }
}