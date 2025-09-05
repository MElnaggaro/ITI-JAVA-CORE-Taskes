package Ch8.Ex4;

public class Main {
    public static void main(String[] args) {
        String test1 = "HelloWorld";
        String test2 = "Hello123";
        System.out.println(test1 + " contains only alphabets? " + isOnlyAlphabets(test1));
        System.out.println(test2 + " contains only alphabets? " + isOnlyAlphabets(test2));
    }
    public static boolean isOnlyAlphabets(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isLetter(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}