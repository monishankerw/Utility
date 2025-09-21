package com.InterviewsQuestionPrc.string;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StringQestions {

    public static class ReverseString {
        public static void main(String[] args) {
            String s1 = "Monishanker";
            StringBuilder sb = new StringBuilder();
            for (int i = s1.length() - 1; i >= 0; i--) {
                sb.append(s1.charAt(i));
            }
            System.out.println(sb.toString());
        }
    }

    public static class PalindromeString {
        public static void main(String[] args) {
            String s1 = "madam";
            StringBuilder sb = new StringBuilder();
            for (int i = s1.length() - 1; i >= 0; i--) {
                sb.append(s1.charAt(i));
            }
            if (sb.toString().equals(s1)) {
                System.out.println("Palindrome String");
            } else {
                System.out.println("Not Palindrome String");
            }
        }
    }

    public static class ReverseWord {
        public static void main(String[] args) {
            String str = "This is sentence";
            String[] s = str.split(" ");
            StringBuilder builder = new StringBuilder();
            for (int i = s.length - 1; i >= 0; i--) {
                builder.append(s[i]).append(" ");
            }
            System.out.println(builder.toString().trim());
        }
    }

    public static class LongestWord {
        public static void main(String[] args) {
            String str = "This is sentence";
            String[] s = str.split(" ");
            String longestWord = "";
            for (String s1 : s) {
                if (s1.length() > longestWord.length()) {
                    longestWord = s1;
                }
            }
            System.out.println(longestWord);
        }
    }

    public static class ShortestWord {
        public static void main(String[] args) {
            String str = "This is sentence";
            String[] s = str.split(" ");

            // Initialize shortestWord with the first word
            String shortestWord = s[0];

            for (String s1 : s) {
                if (s1.length() < shortestWord.length()) {
                    shortestWord = s1;
                }
            }

            System.out.println("Shortest word: " + shortestWord);
        }
    }

    public static class FindEvenLength {
        public static void main(String[] args) {
            String str = "This is sentence odd";
            String[] s = str.split(" ");
            StringBuilder builder = new StringBuilder();
            for (String s1 : s) {
                if (s1.length() % 2 == 0) {
                    builder.append(s1).append(" ");
                }
            }
            System.out.println(builder.toString().trim());

        }
    }

    public static class CountVowels {
        public static void main(String[] args) {
            String str = "This is sentence odd";
            Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u');
            int count = 0;

            for (char c : str.toLowerCase().toCharArray()) {
                if (vowels.contains(c)) {
                    count++;
                }
            }

            System.out.println("Number of vowels: " + count);
        }
    }

    public static class WordCount {
        public static void main(String[] args) {
            String str = "This is sentence odd";
            str = str.trim();
            if (str.isEmpty()) {
            }
            int count = 1;
            for (int i = 0; i < str.length() - 1; i++) {
                if (str.charAt(i) == ' ' && str.charAt(i + 1) != ' ') {
                    count++;
                }
            }
            System.out.println(count);
        }
    }

    public static class Anagram {
        public static void main(String[] args) {
            String str1 = "listen";
            String str2 = "silent";
            if (str1.length() != str2.length()) {
                System.out.println("Not Anagram");

            }
            char[] arr1 = str1.toCharArray();
            char[] arr2 = str2.toCharArray();
            Arrays.sort(arr1);
            Arrays.sort(arr2);
            if (Arrays.equals(arr1, arr2)) {
                System.out.println("Anagram");
            } else {
                System.out.println("Not Anagram");
            }
        }
    }

    public static class IsSubstring {
        public static void main(String[] args) {
            String s1 = "hello";
            String s2 = "ell";
            if (s1.contains(s2)) {
                System.out.println("String is Substring");
            } else {
                System.out.println("String is not Substring");
            }
        }
    }

    public static class ReplaceChar {
        public static void main(String[] args) {
            String str = "hello world";
            char oldChar = 'o';
            char newChar = 'x';
            String replace = str.replace(oldChar, newChar);
            System.out.println(replace);
        }
    }

    public static class LongestCommonPrefix {
        public static void main(String[] args) {
            String[] words = {"flower", "flow", "flight"};


            System.out.println("Traditional LCP: " + longestCommonPrefixTraditional(words));
        }

        // ✅ Traditional Approach (Using Iteration)
        public static String longestCommonPrefixTraditional(String[] strs) {
            if (strs == null || strs.length == 0) return "";

            String prefix = strs[0];
            for (String s : strs) {
                while (s.indexOf(prefix) != 0) { // Reduce prefix until it matches
                    prefix = prefix.substring(0, prefix.length() - 1);
                    if (prefix.isEmpty()) return "";
                }
            }
            return prefix;
        }
    }
    public static class PalindromicSubstrings {
        public static void main(String[] args) {
            String str = "abc";
            System.out.println("Count of palindromic substrings: " + countPalindromicSubstrings(str));
        }

        private static int countPalindromicSubstrings(String s) {
            int count = 0;
            for (int i = 0; i < s.length(); i++) {
                count += expandAroundCenter(s, i, i);
                count += expandAroundCenter(s, i, i + 1);
            }
            return count;
        }

        private static int expandAroundCenter(String s, int left, int right) {
            int count = 0;
            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                count++;
                left--;
                right++;
            }
            return count;
        }
    }
    public static class StringRotations {
        public static void main(String[] args) {
            String a = "HELLO";
            String b = "LOHEL";

            System.out.println("Using Traditional Approach:");
            if (checkRotationTraditional(a, b)) {
                System.out.println("Given Strings are rotations of each other");
            } else {
                System.out.println("Given Strings are not rotations of each other");
            }


        }

        private static boolean checkRotationTraditional(String a, String b) {
            if (a.length() != b.length()) {
                return false;
            }
            String temp = a + a;
            return temp.contains(b);
        }
    }
    public static class PalindromeIgnoreNonAlphanumeric {
        public static void main(String[] args) {
            String str = "A man, a plan, a canal: Panama";
            System.out.println("Is palindrome: " + isPalindrome(str));
        }

        private static boolean isPalindrome(String str) {
            String cleaned = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
            return cleaned.equals(new StringBuilder(cleaned).reverse().toString());
        }
    }
    public static class UniqueChars {
        public static void main(String[] args) {
            String str = "unique";
            System.out.println("Unique characters: " + findUniqueCharacters(str));
        }

        private static String findUniqueCharacters(String str) {
            StringBuilder unique = new StringBuilder();
            for (char ch : str.toCharArray()) {
                if (unique.indexOf(String.valueOf(ch)) == -1) {
                    unique.append(ch);
                }
            }
            return unique.toString();
        }
    }
    public static class Permutations {
        public static void main(String[] args) {
            String str = "abc";
            List<String> permutations = new ArrayList<>();
            generatePermutations(str, "", permutations);
            System.out.println(permutations);
        }

        private static void generatePermutations(String str, String prefix, List<String> permutations) {
            if (str.isEmpty()) {
                permutations.add(prefix);
            } else {
                for (int i = 0; i < str.length(); i++) {
                    String newPrefix = prefix + str.charAt(i);
                    String remaining = str.substring(0, i) + str.substring(i + 1);
                    generatePermutations(remaining, newPrefix, permutations);
                }
            }
        }
    }
    public static class SubsequenceCheck {
        public static void main(String[] args) {
            String s1 = "abc";
            String s2 = "ahbgdc";
            System.out.println("Is subsequence: " + isSubsequence(s1, s2));
        }

        private static boolean isSubsequence(String s1, String s2) {
            int index1 = 0;
            int index2 = 0;
            while (index1 < s1.length() && index2 < s2.length()) {
                if (s1.charAt(index1) == s2.charAt(index2)) {
                    index1++;
                }
                index2++;
            }
            return index1 == s1.length();
        }
    }
    public static class LongestPalindromicSubstring {
        public static void main(String[] args) {
            String str = "babad";
            System.out.println("Longest palindromic substring: " + longestPalindromicSubstring(str));
        }

        private static String longestPalindromicSubstring(String s) {
            if (s.isEmpty()) return "";
            String longest = "";
            for (int i = 0; i < s.length(); i++) {
                String odd = expandAroundCenter(s, i, i);
                String even = expandAroundCenter(s, i, i + 1);
                String max = odd.length() > even.length() ? odd : even;
                if (max.length() > longest.length()) {
                    longest = max;
                }
            }
            return longest;
        }

        private static String expandAroundCenter(String s, int left, int right) {
            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                left--;
                right++;
            }
            return s.substring(left + 1, right);
        }
    }
    public static class SubstringSearch {
        public static void main(String[] args) {
            String text = "hello world";
            String pattern = "world";
            int result = bruteForceSearch(text, pattern);
            System.out.println("Pattern found at index: " + result);
        }

        private static int bruteForceSearch(String text, String pattern) {
            int n = text.length();
            int m = pattern.length();

            for (int i = 0; i <= n - m; i++) {
                int j;
                for (j = 0; j < m; j++) {
                    if (text.charAt(i + j) != pattern.charAt(j)) {
                        break;
                    }
                }
                if (j == m) return i; // Found pattern
            }
            return -1; // Not found
        }
    }
    public static class CountDistinctSubstrings {
        public static void main(String[] args) {
            String str = "banana";

            // Without Java 8
            System.out.println("Distinct substrings count (Without Java 8): " + countDistinctSubstringsWithoutJava8(str));

            // With Java 8 Streams
            System.out.println("Distinct substrings count (With Java 8): " + countDistinctSubstringsWithJava8(str));
        }

        // ✅ Without Java 8 (Using Nested Loops)
        private static int countDistinctSubstringsWithoutJava8(String s) {
            Set<String> substrings = new HashSet<>();
            for (int i = 0; i < s.length(); i++) {
                for (int j = i + 1; j <= s.length(); j++) {
                    substrings.add(s.substring(i, j));
                }
            }
            return substrings.size();
        }

        // ✅ With Java 8 Streams
        private static int countDistinctSubstringsWithJava8(String s) {
            return (int) IntStream.range(0, s.length())  // Start indexes
                    .boxed()
                    .flatMap(i -> IntStream.range(i + 1, s.length() + 1)  // End indexes
                            .mapToObj(j -> s.substring(i, j)))  // Generate substrings
                    .collect(Collectors.toSet())  // Collect unique substrings
                    .size();
        }
    }
    public static class LongestPrefixSuffix {
        public static void main(String[] args) {
            String str = "ababcababc";
            System.out.println("Longest prefix suffix: " + longestPrefixSuffix(str));
        }

        // This method finds the longest prefix which is also a suffix in the given string.
        private static String longestPrefixSuffix(String str) {
            int n = str.length();
            String prefixSuffix = "";
            // Iterate through the first half of the string
            for (int i = 0; i < n / 2; i++) {
                prefixSuffix = str.substring(0, i + 1);
                // Log the current prefix being evaluated
                System.out.println("Current prefix/suffix: " + prefixSuffix);
            }
            return prefixSuffix;
        }
    }
}

