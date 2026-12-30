package Basic;

//1. Create the custom exception
class InvalidAgeException extends Exception {
 public InvalidAgeException(String message) {
     super(message);
 }
}

//2. Use the custom exception
public class VoterValidation {
 static void checkAge(int age) throws InvalidAgeException {
     if (age < 18) {
         throw new InvalidAgeException("Not eligible to vote.");
     } else {
         System.out.println("Eligible to vote!");
     }
 }

 public static void main(String[] args) {
     try {
         checkAge(16);
     } catch (InvalidAgeException e) {
         System.out.println("Exception Caught: " + e.getMessage());
     }
 }
}
