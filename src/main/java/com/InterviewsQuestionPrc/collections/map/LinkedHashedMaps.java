package com.InterviewsQuestionPrc.collections.map;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class LinkedHashedMaps {

    public static void main(String[] args) {

        // 1. First non-repeating number
        int[] arr = {1, 2, 1, 2, 3, 4, 5, 4, 6};
        System.out.println("Traditional First Non-Repeating Number: " + firstNonRepeatingNumber(arr));
        firstNonRepeatingNumberJava8(arr).ifPresentOrElse(
                e -> System.out.println("Java 8 First Non-Repeating Number: " + e.getKey()),
                () -> System.out.println("Java 8: No non-repeating number")
        );
        System.out.println("Print Repeating Number: " + printRepeatingNumber(arr));

        // 2. First non-repeated character from string
        String str1 = "swiss";
        System.out.println("Traditional First Non-Repeated Char: " + findFirstNonRepeatedChar(str1));
        findFirstNonRepeatedCharJava8(str1).ifPresentOrElse(
                s -> System.out.println("Java 8 First Non-Repeated Char: " + s),
                () -> System.out.println("Java 8: No non-repeating character")
        );

        // 3. All non-repeated characters
        String str2 = "hello world java";
        System.out.println("Traditional All Non-Repeated Chars: " + findAllNonRepeatedChars(str2));
        System.out.println("Java 8 All Non-Repeated Chars: " + findAllNonRepeatedCharsJava8(str2));

        // 4. First repeated word
        String str3 = "Java is fun and Java is popular";
        System.out.println("Traditional First Repeated Word: " + findFirstRepeatedWord(str3));
        findFirstRepeatedWordJava8(str3).ifPresentOrElse(
                word -> System.out.println("Java 8 First Repeated Word: " + word),
                () -> System.out.println("Java 8: No repeated word")
        );

        // 5. First non-repeated word (with cleaning)
        System.out.println("Traditional First Non-Repeated Word: " + findFirstNonRepeatedWord(str3));
        findFirstNonRepeatedWordJava8(str3).ifPresentOrElse(
                word -> System.out.println("Java 8 First Non-Repeated Word: " + word),
                () -> System.out.println("Java 8: No non-repeating word")
        );

        // 6. Index of first non-repeating character
        String str4 = "loveleetcode";
        System.out.println("Index of First Non-Repeating Character: " + indexOfFirstNonRepeatingChar(str4));

        // 7. First repeating character
        System.out.println("First Repeating Char: " + firstRepeatingChar("interview"));

        // 8. First non-repeated word (without cleaning)
        System.out.println("First Non-Repeated Word: " + firstNonRepeatedWord("this is a test this is only a test"));

        // 9. Character with maximum occurrence
        System.out.println("Max Occurrence Char: " + charWithMaxOccurrence("banana"));

        // 10. Remove duplicates while preserving order
        System.out.println("Remove Duplicates: " + removeDuplicatesPreserveOrder("aabbccddeeffgghhiijj"));
    }

    private static String printRepeatingNumber(int[] arr) {
        Map<Integer, Integer> map = new LinkedHashMap<>();
        Set<Integer> set = new HashSet<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1)
                set.add(entry.getKey());
        }
        return set.toString();
    }

    // 1. Traditional: First non-repeating number in array
    private static int firstNonRepeatingNumber(int[] arr) {
        Map<Integer, Integer> map = new LinkedHashMap<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1)
                return entry.getKey();
        }
        return -1;
    }

    // 1. Java 8: First non-repeating number in array
    private static Optional<Map.Entry<Integer, Long>> firstNonRepeatingNumberJava8(int[] arr) {
        return Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .findFirst();
    }

    // 2. Traditional: First non-repeated character in string
    private static String findFirstNonRepeatedChar(String str) {
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1)
                return String.valueOf(entry.getKey());
        }
        return "No Unique Character";
    }

    // 2. Java 8: First non-repeated character in string
    private static Optional<String> findFirstNonRepeatedCharJava8(String str) {
        return str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(e -> String.valueOf(e.getKey()))
                .findFirst();
    }

    // 3. Traditional: All non-repeated characters in string
    private static List<Character> findAllNonRepeatedChars(String str) {
        str = str.replaceAll("\\s+", "");
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        List<Character> result = new ArrayList<>();
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) result.add(entry.getKey());
        }
        return result;
    }

    // 3. Java 8: All non-repeated characters in string
    private static List<Character> findAllNonRepeatedCharsJava8(String str) {
        str = str.replaceAll("\\s+", "");
        return str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    // 4. Traditional: First repeated word in string
    private static String findFirstRepeatedWord(String str) {
        String[] words = str.split("\\s+");
        Map<String, Integer> map = new LinkedHashMap<>();
        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) return entry.getKey();
        }
        return "No repeated word";
    }

    // 4. Java 8: First repeated word in string
    private static Optional<String> findFirstRepeatedWordJava8(String str) {
        return Arrays.stream(str.split("\\s+"))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .findFirst();
    }

    // 5. Traditional: First non-repeated word in string (with cleaning)
    private static String findFirstNonRepeatedWord(String str) {
        str = str.toLowerCase().replaceAll("[^a-z0-9\\s]", "");
        String[] words = str.split("\\s+");
        Map<String, Integer> map = new LinkedHashMap<>();
        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }
        for (String word : words) {
            if (map.get(word) == 1) return word;
        }
        return "No unique word found";
    }

    // 5. Java 8: First non-repeated word in string (with cleaning)
    private static Optional<String> findFirstNonRepeatedWordJava8(String str) {
        return Arrays.stream(str.toLowerCase()
                        .replaceAll("[^a-z0-9\\s]", "")
                        .split("\\s+"))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst();
    }

    // 6. Traditional: Index of first non-repeating character in string
    private static int indexOfFirstNonRepeatingChar(String str) {
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) return str.indexOf(entry.getKey());
        }
        return -1;
    }

    // 7. First repeating character in string
    public static Character firstRepeatingChar(String str) {
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) return entry.getKey();
        }
        return null;
    }

    // 8. First non-repeated word in string (without cleaning)
    public static String firstNonRepeatedWord(String str) {
        String[] words = str.split("\\s+");
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) return entry.getKey();
        }
        return null;
    }

    // 9. Character with maximum occurrence (preserves order for tie-breaker)
    public static Character charWithMaxOccurrence(String str) {
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        int max = 0;
        Character result = null;
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                result = entry.getKey();
            }
        }
        return result;
    }

    // 10. Remove duplicates while preserving first occurrence order
    public static String removeDuplicatesPreserveOrder(String str) {
        LinkedHashMap<Character, Boolean> map = new LinkedHashMap<>();
        for (char c : str.toCharArray()) {
            map.putIfAbsent(c, true);
        }
        StringBuilder sb = new StringBuilder();
        for (Character c : map.keySet()) {
            sb.append(c);
        }
        return sb.toString();
    }
}