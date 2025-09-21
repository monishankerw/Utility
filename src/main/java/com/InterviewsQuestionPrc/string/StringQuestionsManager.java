package com.InterviewsQuestionPrc.string;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StringQuestionsManager {

    /* -------------------------- EASY LEVEL -------------------------- */

    public static class ReverseString {
        public static void run() {
            String s = "Monishanker";
            System.out.println(new StringBuilder(s).reverse());
        }
    }

    public static class PalindromeString {
        public static void run() {
            String s = "madam";
            System.out.println(s.equals(new StringBuilder(s).reverse().toString()) ? "Palindrome" : "Not Palindrome");
        }
    }

    public static class ReverseWords {
        public static void run() {
            String str = "This is sentence";
            String[] words = str.split(" ");
            String result = String.join(" ", Arrays.stream(words).sorted(Comparator.reverseOrder()).toArray(String[]::new));
            System.out.println(result);
        }
    }

    public static class LongestWord {
        public static void run() {
            String[] words = "This is sentence".split(" ");
            String longest = Arrays.stream(words).max(Comparator.comparingInt(String::length)).orElse("");
            System.out.println("Longest Word: " + longest);
        }
    }

    public static class ShortestWord {
        public static void run() {
            String[] words = "This is sentence".split(" ");
            String shortest = Arrays.stream(words).min(Comparator.comparingInt(String::length)).orElse("");
            System.out.println("Shortest Word: " + shortest);
        }
    }

    public static class EvenLengthWords {
        public static void run() {
            String[] words = "This is sentence odd".split(" ");
            Arrays.stream(words).filter(w -> w.length() % 2 == 0).forEach(System.out::println);
        }
    }

    public static class CountVowels {
        public static void run() {
            String s = "This is sentence odd";
            long count = s.toLowerCase().chars().filter(c -> "aeiou".indexOf(c) >= 0).count();
            System.out.println("Vowel Count: " + count);
        }
    }

    public static class WordCount {
        public static void run() {
            String str = "This is sentence odd".trim();
            System.out.println("Word Count: " + (str.isEmpty() ? 0 : str.split("\\s+").length));
        }
    }

    public static class ReplaceCharacter {
        public static void run() {
            String str = "hello world";
            System.out.println(str.replace('o', 'x'));
        }
    }

    public static class IsSubstring {
        public static void run() {
            System.out.println("hello".contains("ell") ? "Substring" : "Not Substring");
        }
    }

    public static class UniqueCharacters {
        public static void run() {
            String s = "unique";
            StringBuilder result = new StringBuilder();
            for (char c : s.toCharArray()) {
                if (result.indexOf(String.valueOf(c)) == -1) result.append(c);
            }
            System.out.println("Unique Characters: " + result);
        }
    }

    /* -------------------------- MEDIUM LEVEL -------------------------- */

    public static class IsAnagram {
        public static void run() {
            String s1 = "listen", s2 = "silent";
            char[] a1 = s1.toCharArray(), a2 = s2.toCharArray();
            Arrays.sort(a1);
            Arrays.sort(a2);
            System.out.println(Arrays.equals(a1, a2) ? "Anagram" : "Not Anagram");
        }
    }

    public static class IgnoreCasePalindrome {
        public static void run() {
            String s = "A man, a plan, a canal: Panama";
            String clean = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
            System.out.println(clean.equals(new StringBuilder(clean).reverse().toString()) ? "Palindrome" : "Not Palindrome");
        }
    }

    public static class SubsequenceCheck {
        public static void run() {
            String s1 = "abc", s2 = "ahbgdc";
            int i = 0, j = 0;
            while (i < s1.length() && j < s2.length()) {
                if (s1.charAt(i) == s2.charAt(j)) i++;
                j++;
            }
            System.out.println(i == s1.length() ? "Subsequence" : "Not Subsequence");
        }
    }

    public static class StringRotations {
        public static void run() {
            String a = "HELLO", b = "LOHEL";
            System.out.println((a.length() == b.length() && (a + a).contains(b)) ? "Rotations" : "Not Rotations");
        }
    }

    public static class LongestCommonPrefix {
        public static void run() {
            String[] arr = {"flower", "flow", "flight"};
            String prefix = arr[0];
            for (String s : arr) {
                while (!s.startsWith(prefix)) {
                    prefix = prefix.substring(0, prefix.length() - 1);
                }
            }
            System.out.println("LCP: " + prefix);
        }
    }

    public static class SubstringSearch {
        public static void run() {
            String text = "hello world", pattern = "world";
            System.out.println(text.indexOf(pattern)); // Built-in version
        }
        public class LongestSubstring {
            public static int lengthOfLongestSubstring(String s) {
                Set<Character> set = new HashSet<>();
                int left = 0, right = 0, maxLength = 0;

                while (right < s.length()) {
                    char ch = s.charAt(right);
                    if (!set.contains(ch)) {
                        set.add(ch);
                        maxLength = Math.max(maxLength, right - left + 1);
                        right++;
                    } else {
                        set.remove(s.charAt(left));
                        left++;
                    }
                }
                return maxLength;
            }

            public static void main(String[] args) {
                String input = "abcabcbb";
                System.out.println("Length of longest substring without repeating characters: " +
                        lengthOfLongestSubstring(input));
            }
        }
    }

    /* -------------------------- HARD LEVEL -------------------------- */

    public static class CountPalindromicSubstrings {
        public static void run() {
            String s = "abc";
            int count = 0;
            for (int i = 0; i < s.length(); i++) {
                count += expand(s, i, i) + expand(s, i, i + 1);
            }
            System.out.println("Palindromic Substrings: " + count);
        }

        private static int expand(String s, int l, int r) {
            int count = 0;
            while (l >= 0 && r < s.length() && s.charAt(l--) == s.charAt(r++)) count++;
            return count;
        }
    }

    public static class LongestPalindromicSubstring {
        public static void run() {
            String s = "babad", res = "";
            for (int i = 0; i < s.length(); i++) {
                String odd = expand(s, i, i), even = expand(s, i, i + 1);
                String max = odd.length() > even.length() ? odd : even;
                if (max.length() > res.length()) res = max;
            }
            System.out.println("Longest Palindrome: " + res);
        }

        private static String expand(String s, int l, int r) {
            while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                l--; r++;
            }
            return s.substring(l + 1, r);
        }
    }

    public static class GeneratePermutations {
        public static void run() {
            List<String> result = new ArrayList<>();
            permute("abc", "", result);
            System.out.println("Permutations: " + result);
        }

        private static void permute(String s, String prefix, List<String> out) {
            if (s.isEmpty()) out.add(prefix);
            for (int i = 0; i < s.length(); i++) {
                permute(s.substring(0, i) + s.substring(i + 1), prefix + s.charAt(i), out);
            }
        }
    }

    public static class CountDistinctSubstrings {
        public static void run() {
            String s = "banana";
            Set<String> substrings = new HashSet<>();
            for (int i = 0; i < s.length(); i++) {
                for (int j = i + 1; j <= s.length(); j++) {
                    substrings.add(s.substring(i, j));
                }
            }
            System.out.println("Distinct Substrings: " + substrings.size());
        }
    }

    public static class LongestPrefixSuffix {
        public static void run() {
            String str = "ababcababc";
            int len = 0;
            int i = 1;
            while (i < str.length()) {
                if (str.charAt(i) == str.charAt(len)) {
                    len++;
                    i++;
                } else {
                    if (len != 0) {
                        len--;
                    } else {
                        i++;
                    }
                }
            }
            System.out.println("LPS Length (KMP logic): " + len);
        }
    }

    /* -------------------------- RUN ANY MODULE -------------------------- */
    public static void main(String[] args) {
        ReverseString.run();
        PalindromeString.run();
        ReverseWords.run();
        LongestWord.run();
        ShortestWord.run();
        EvenLengthWords.run();
        CountVowels.run();
        WordCount.run();
        ReplaceCharacter.run();
        IsSubstring.run();
        UniqueCharacters.run();

        IsAnagram.run();
        IgnoreCasePalindrome.run();
        SubsequenceCheck.run();
        StringRotations.run();
        LongestCommonPrefix.run();
        SubstringSearch.run();

        CountPalindromicSubstrings.run();
        LongestPalindromicSubstring.run();
        GeneratePermutations.run();
        CountDistinctSubstrings.run();
        LongestPrefixSuffix.run();
    }
}
