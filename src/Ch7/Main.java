package Ch7;

public class Main {
    public static void main(String[] args) {
        ExceptionThrower thrower = new ExceptionThrower();

        try {
            thrower.checkAge(15); // less than 18
        } catch (MyCustomException e) {
            System.out.println("Age error: " + e.getMessage());
        } finally {
            System.out.println("Age check completed");
        }

        try {
            thrower.checkSalary(2500); // less than 3000
        } catch (MyCustomException e) {
            System.out.println("Salary error: " + e.getMessage());
        } finally {
            System.out.println("Salary check completed");
        }

        try {
            thrower.checkName(""); // empty name
        } catch (MyCustomException e) {
            System.out.println("Name error: " + e.getMessage());
        } finally {
            System.out.println("Name check completed");
        }
    }
}