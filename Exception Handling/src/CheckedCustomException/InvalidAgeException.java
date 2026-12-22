package CheckedCustomException;

public class InvalidAgeException extends Exception {

    public InvalidAgeException()                // Default Constructor 
    {            

    }

    public InvalidAgeException(String errorMsg)    // Parameterized Constructor 
    {

        super(errorMsg);

    }
}