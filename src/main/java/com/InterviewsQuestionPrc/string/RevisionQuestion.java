package com.InterviewsQuestionPrc.string;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RevisionQuestion {
    public static class NonRepeatedWord {
        public static void main(String[] args) {
            String str = "This is a sample string string is This.";
            System.out.println("Non-repeated word: " + findNonRepeatedWord(str));
            System.out.println("Non-repeated word java8: " + findFirstNonRepeatedWord8(str));
        }


        private static String findNonRepeatedWord(String str) {
            Map<String, Integer> map = new LinkedHashMap<>();
            // Convert to lower case and remove punctuation
            String cleanedStr = str.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", "");
            String[] words = cleanedStr.trim().split("\\s+");

            for (String word : words) {
                map.put(word, map.getOrDefault(word, 0) + 1);
            }

            for (String word : words) {
                if (map.get(word) == 1) {
                    return word;
                }
            }

            return "No unique word found";
        }
    }

    private static String findFirstNonRepeatedWord8(String str) {
        String cleaned = str.toLowerCase().replaceAll("[^a-z0-9\\s]", "");

        // Split and process words
        String[] words = cleaned.split("\\s+");

        // Count word frequency using LinkedHashMap to preserve insertion order
        Map<String, Long> wordCount = Arrays.stream(words)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

        // Find and return the first non-repeated word
        return wordCount.entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse("No unique word found");
    }
}


