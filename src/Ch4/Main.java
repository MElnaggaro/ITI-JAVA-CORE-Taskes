package Ch4;

import java.util.Scanner;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String sentence = console.nextLine();
        System.out.print("Enter word: ");
        String word = console.next();
        CountWithSplit(sentence, word);
        CountWithIndex(sentence, word);

        CountWithTokenizer(sentence, word);

        CountWithRegex(sentence);

    }

    public static void CountWithSplit(String str, String word) {
        String[] words = str.split(" ");
        int count = 0;
        for (String wo : words) {
            if (wo.equals(word)) {
                count++;
            }
        }
        System.out.println("The word :" + word + " exists " + count + " times");
    }

    public static void CountWithIndex(String str, String word) {
        int index = 0;
        int count = 0;
        while ((index = str.indexOf(word, index)) != -1) {
            count++;
            index += word.length();
        }
        System.out.println("The word :" + word + " exists " + count + " times");
    }

    public static void CountWithTokenizer(String str, String word) {
        StringTokenizer tokenizer = new StringTokenizer(str);
        int count = 0;
        while (tokenizer.hasMoreTokens()) {
            if (tokenizer.nextToken().equals(word)) {
                count++;
            }
        }
        System.out.println("The word :" + word + " exists " + count + " times");
    }

    public static void CountWithRegex(String str) {
        Pattern pattern = Pattern.compile("\\b\\w+\\b");
        Matcher matcher = pattern.matcher(str);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        System.out.println("The sentence has " + count + " words");
    }

}
