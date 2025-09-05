package Ch9;

import java.util.*;

public class Main {

    private static final String[] WORDS = {
            "Barcelona", "Real Madrid", "Manchester United", "Liverpool", "Chelsea", "Arsenal", "Juventus", "AC Milan",
            "Inter Milan", "Bayern Munich",
            "Borussia Dortmund", "Paris Saint-Germain", "Monaco", "Ajax", "PSV Eindhoven", "Porto", "Benfica",
            "Sporting CP", "Roma", "Atletico Madrid"
    };

    private static final Map<Character, SortedSet<String>> wordMap = new HashMap<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        buildDictionary(WORDS);
        System.out.println("All letters and corresponding words:");
        printAll();
        char c;
        while (true) {
            System.out.print("Enter a Char to Show the Words: ");
            String input = scanner.next();
            if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
                System.out.println("Please enter a single alphabet letter.");
                continue;
            }
            c = input.charAt(0);
            if (!wordMap.containsKey(Character.toLowerCase(c))) {
                System.out.println("No words found for letter '" + c + "'. Try again.");
                continue;
            }
            break;
        }
        System.out.println("Words starting with '" + c + "':");
        printWordsOfLetter(c);
    }

    private static void buildDictionary(String WORDS[]) {
        for (String word : WORDS) {
            char firstChar = Character.toLowerCase(word.charAt(0));
            wordMap.computeIfAbsent(firstChar, k -> new TreeSet<>()).add(word);
        }
    }

    public static void printAll() {
        List<Character> keys = new ArrayList<>(wordMap.keySet());
        Collections.sort(keys);
        for (Character key : keys) {
            System.out.print(key + ": ");
            System.out.println(wordMap.get(key));
        }
    }

    public static void printWordsOfLetter(char letter) {
        letter = Character.toLowerCase(letter);
        SortedSet<String> words = wordMap.get(letter);
        if (words == null || words.isEmpty()) {
            System.out.println("No words found for letter '" + letter + "'.");
        } else {
            System.out.println(words);
        }
    }
}