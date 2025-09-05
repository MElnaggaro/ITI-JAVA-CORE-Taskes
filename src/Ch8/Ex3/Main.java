package Ch8.Ex3;

public class Main {
    public static void main(String[] args) {
        String string1 = "Hello";
        String string2 = "World!";

        // Example: longer string
        String longer = StringUtils.betterString(string1, string2, (s1, s2) -> s1.length() > s2.length());
        System.out.println("Longer: " + longer);

        // Example: always return first string
        String first = StringUtils.betterString(string1, string2, (s1, s2) -> true);
        System.out.println("First: " + first);
    }
}
