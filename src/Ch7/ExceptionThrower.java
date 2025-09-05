package Ch7;

public class ExceptionThrower {
    public void checkAge(int age) throws MyCustomException {
        if (age < 18) {
            throw new MyCustomException("Age must be 18 or older");
        }
    }

    public void checkSalary(double salary) throws MyCustomException {
        if (salary < 3000) {
            throw new MyCustomException("Salary must be at least 3000");
        }
    }

    public void checkName(String name) throws MyCustomException {
        if (name == null || name.trim().isEmpty()) {
            throw new MyCustomException("Name cannot be empty");
        }
    }
}