package Day3.java;

public class InsufficientBalanceException {
    extends Exception
    {

    public Insufficient BalanceException(String message) {
        super(message);
    }
}}

public class CustomExceptionDemo {
    public static void main(Strig[] args) {
        try {
            validateAge(15);
        } catch (CustomExceptione e) {
            System.err.println("Caught a custom exception:" + e.getMessage());
        }
    }

    public static void validateAge(int age) throws CustomException {
        if (age<12) {
            throw new 
        }
    }
}CustomException("Age must be at least 12 to register.");}else{System.out.println("Age is valid for registration.");}}}