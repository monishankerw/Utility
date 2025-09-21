package com.InterviewsQuestionPrc.string;

import java.util.*;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;


public class StringQuestion {
    /**
     * ✅ Q1. What is Mutable and Immutable String in Java?
     *
     * ⸻
     *
     * 🔹 Immutable String (e.g., String class)
     * 	•	Once a String object is created, its value cannot be changed.
     * 	•	Any modification creates a new object in memory.
     *
     * 🔸 Example:
     *
     * String str = "Hello";
     * str.concat(" World");  // This does NOT change 'str'
     * System.out.println(str);  // Output: Hello
     *
     * 	•	If you do:
     *
     * str = str.concat(" World");
     * System.out.println(str);  // Output: Hello World
     *
     * Now a new object is created and assigned to str.
     *
     * ⸻
     *
     * 🔹 Mutable String (e.g., StringBuilder and StringBuffer)
     * 	•	Allows modification of the object without creating a new one.
     * 	•	Efficient for operations like append, delete, insert, etc.
     *
     * 🔸 Example:
     *
     * StringBuilder sb = new StringBuilder("Hello");
     * sb.append(" World");
     * System.out.println(sb);  // Output: Hello World
     *
     * No new object is created; the same object is modified.
     *
     * ⸻
     *
     * ✅ Summary Table:
     *
     * Feature	String	StringBuilder / StringBuffer
     * Mutability	❌ Immutable	✅ Mutable
     * Thread-Safe	❌ No	🔸 No (Builder), ✅ Yes (Buffer)
     * Performance	⛔ Slower	✅ Faster for modifications
     * Memory Use	📈 Higher (new object every time)	📉 Lower (same object modified)
     *
     *
     */
    /**
     * Q2. How To create Immutable String in Java?
     * Rules to design Immutable Class:
     * 1. Make class final
     * 2.Make Variable final and private
     * 3. Initialize variable in constructor
     * 4. Use only getter method and does not use Setter.
     */
    public static final class A {
        private final int i;

        public A(int i) {
            this.i = i;
        }

        public int getI() {
            return i;
        }

        public static void main(String[] args) {
            A a = new A(12);
            System.out.println(a.getI());
        }
    }
    /**
     * <p>
     * ✅ 1. What is the difference between String, StringBuilder, and StringBuffer?
     * <p>
     * Answer:
     * <p>
     * Feature	 String	      StringBuilder	StringBuffer
     * Mutability	❌ Immutable	✅ Mutable	✅ Mutable
     * Thread-Safe	✅ Yes (immutable)	❌ No	✅ Yes (synchronized)
     * Performance	❌ Slowest	✅ Fastest	⚠️ Medium (slower due to sync)
     * Storage	SCP + Heap	Heap only	Heap only
     * Use Case	Constant values	Fast single-threaded ops	Safe multi-threaded ops
     * <p>
     * <p>
     * ⸻
     * <p>
     * ✅ 2. Why is String immutable in Java?
     * <p>
     * Answer:
     * •	For security, thread safety, and performance optimizations like String Constant Pool (SCP) reuse.
     * •	Immutable strings reduce memory leaks and make strings safe to share.
     * <p>
     * ⸻
     * <p>
     * ✅ 3. Why are StringBuilder and StringBuffer mutable?
     * <p>
     * Answer:
     * •	They use an internal char[] array that allows in-place modifications.
     * •	No new objects are created for changes like append(), insert(), or delete().
     * •	Improves performance and memory usage during frequent modifications.
     * <p>
     * ⸻
     * <p>
     * ✅ 4. Why is StringBuilder preferred over StringBuffer?
     * <p>
     * Answer:
     * •	StringBuilder is faster because it’s not synchronized, making it ideal for single-threaded environments.
     * •	StringBuffer is thread-safe, but slower due to synchronization overhead.
     * <p>
     * ⸻
     * <p>
     * ✅ 5. When should you use StringBuilder, StringBuffer, or String?
     * <p>
     * Scenario	Use Class
     * Single-threaded string manipulation	StringBuilder ✅
     * Multi-threaded with shared string object	StringBuffer ✅
     * Fixed or constant strings	String ✅
     * <p>
     * <p>
     * ⸻
     * <p>
     * ✅ 6. What is the use of StringBuilder in Java?
     * <p>
     * Answer:
     * •	Efficient string modifications: append(), insert(), replace(), delete()
     * •	Used to avoid the overhead of immutable String during multiple changes.
     * •	Faster and more memory-efficient in loops or bulk operations.
     * <p>
     * ⸻
     * <p>
     * ✅ 7. Can you give a performance comparison example?
     * <p>
     * String (Inefficient):
     * <p>
     * String s = "Hello";
     * s += " World"; // Creates a new object
     * <p>
     * StringBuilder (Efficient):
     * <p>
     * StringBuilder sb = new StringBuilder("Hello");
     * sb.append(" World"); // Modifies existing object
     * <p>
     * <p>
     * ⸻
     * <p>
     * ✅ 8. What makes StringBuffer thread-safe?
     * <p>
     * Answer:
     * •	All methods in StringBuffer are synchronized, so only one thread can access a method at a time.
     * •	Ensures safe concurrent access in multi-threaded environments.
     * <p>
     * ⸻
     * <p>
     * ✅ 9. What is the role of SCP (String Constant Pool)?
     * <p>
     * Answer:
     * •	SCP stores unique string literals to save memory.
     * •	When you create String s = "abc", it checks SCP first before creating a new object.
     * <p>
     * ⸻
     * <p>
     * ✅ 10. What happens internally when you use StringBuilder.append()?
     * <p>
     * Answer:
     * •	Appends the new characters to the internal char[] array.
     * •	If capacity is exceeded, it automatically resizes the array.
     * •	No new object is created — improves performance.
     * <p>
     * ⸻
     * <p>
     * Let me know if you’d like this exported to a .pdf or .md file for easy printing or sharing!
     */
    /**
     * 🔍 Difference between '==' and 'equals()' in Java (for Strings):
     *
     * ✅ '==':
     *   1. Compares **memory addresses** (reference comparison).
     *   2. Returns true if **both references point to the same object** in memory.
     *   3. Used for **object identity**.
     *
     * ✅ 'equals()':
     *   1. Compares the **actual content (value)** of two strings.
     *   2. Returns true if the **sequences of characters are the same**.
     *   3. Used for **value comparison**.
     *
     * 🧠 Example:
     *   String a = "hello";
     *   String b = new String("hello");
     *   a == b        → false (different objects)
     *   a.equals(b)   → true  (same value)
     */
    /**
     * * 1. Reverse a given string.
     */
    public static class UpperCase {
        public static void main(String[] args) {
            String str = "Hello World";
            System.out.println("Lowercase string: " + str.toLowerCase());
            System.out.println("Uppercase string: " + str.toUpperCase());

        }
    }

    public static class RemoveWhiteSpace {
        public static void main(String[] args) {
            String str = "Hello World";
            System.out.println("String with whitespace: " + str);
            System.out.println("String without whitespace: " + str.replaceAll("\\s", ""));
        }
    }

    public static class LengthOfStr {
        public static void main(String[] args) {
            String str = "Hello World";
            System.out.println("Length of string: " + str.length());
        }
    }

    public static class ConconentString {
        public static void main(String[] args) {
            String str1 = "Hello";
            String str2 = "World";
            System.out.println("Concatenated string: " + str1.concat(str2));
        }
    }

    public static class CompareTwoStrCaseSensitive {
        public static void main(String[] args) {
            String str1 = "Hello";
            String str2 = "hello";
            System.out.println("Are strings equal: " + str1.equals(str2));
        }
    }

    public static class CompareTwoStrIgnoreCase {
        public static void main(String[] args) {
            String str1 = "Hello";
            String str2 = "hello";
            System.out.println("Are strings equal ignoring case: " + str1.equalsIgnoreCase(str2));
        }
    }

    public static class ConvertStrToCharArray {
        public static void main(String[] args) {
            String str = "Hello World";
            char[] charArray = str.toCharArray();
            System.out.println("Character array: " + Arrays.toString(charArray));
        }
    }

    public static class SplitaSentenceBySpace {
        public static void main(String[] args) {
            String str = "Hello World";
            String[] words = str.split(" ");
            System.out.println("Words in sentence: " + Arrays.toString(words));
        }
    }

    public static class CheckIfStringContsinSubstring {
        public static void main(String[] args) {
            String str = "Hello World";
            String target = "World";
            System.out.println("Does string contain substring: " + str.contains(target));
        }
    }

    /**
     * 3. **Check if a String is a Substring of Another String**
     */
//
    public static class IsSubstring {
        public static void main(String[] args) {
            String str1 = "hello";
            String str2 = "ell";
            System.out.println("Is substring: " + isSubstring(str1, str2));
        }

        private static boolean isSubstring(String str1, String str2) {
            /**
             * ✅ contains() → Checks if a substring exists within the given string.
             * 👉 Example: "hello world".contains("world") returns true
             */
            return str1.contains(str2);
        }
    }

    public static class SubStringFromIndex2ToIndex5 {
        public static void main(String[] args) {
            String str = "Hello World";
            System.out.println("Substring from index 2 to index 5: " + str.substring(2, 5));
        }
    }

    public static class RemoveDigitsFromString {
        public static void main(String[] args) {
            String str = "Hello123World";
            System.out.println("String without digits: " + str.replaceAll("\\d", ""));
        }
    }

    public static class CheckIfStringStartsWithPrefix {
        public static void main(String[] args) {
            String str = "Hello World";
            String prefix = "Hello";
            System.out.println("Does string start with prefix: " + str.startsWith(prefix));
        }
    }

    public static class CheckIfStringEndWithSuffix {
        public static void main(String[] args) {
            String str = "Hello World";
            String suffix = "World";
            System.out.println("Does string end with suffix: " + str.endsWith(suffix));
        }
    }

    public static class ReplaceCharacter {
        public static void main(String[] args) {
            String str = "banana";
            char oldChar = 'a';
            char newChar = 'x';

            String replacedStr = str.replace(oldChar, newChar);

            System.out.println("Original String: " + str);
            System.out.println("Modified String: " + replacedStr);
        }
    }

    public static class CharFrequency {
        public static void main(String[] args) {
            String str = "banana";
            char target = 'a';

            int count = 0;

            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == target) {
                    count++;
                }
            }

            System.out.println("Character '" + target + "' appears " + count + " times.");
        }
    }

    public static class RevString {
        public static void main(String[] args) {
            String str = "Hello World";
            System.out.println("Reverse String::" + revString(str));
            System.out.println("Reversed String (With Java 8): " + reverseWithJava8(str));

        }


        private static String revString(String str) {
            StringBuilder builder = new StringBuilder();
            /**
             •	✅ length() → Returns the number of characters in the string.
             👉 Example: "Hello".length() returns 5
             •	✅ charAt(i) → Returns the character at index i (0-based).
             👉 Example: "Hello".charAt(1) returns 'e'
             **/
            for (int i = str.length() - 1; i >= 0; i--) {
                builder.append(str.charAt(i));
            }
            return builder.toString();
        }
    }

    private static String reverseWithJava8(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    /**
     * * 2. Check if a given string is a palindrome.
     */
    public static class PalindromeCheck {
        public static void main(String[] args) {
            String str = "madam";  // Try with "hello" or "racecar"
            System.out.println("Original String: " + str);
            System.out.println("Is Palindrome? " + isPalindrome(str));
        }

        private static boolean isPalindrome(String str) {
            StringBuilder builder = new StringBuilder();
            for (int i = str.length() - 1; i >= 0; i--) {
                builder.append(str.charAt(i));
            }

            return str.equals(builder.toString());
        }
    }


    public static class StringOperations {
        public static void main(String[] args) {
            String str = "Java Developer";
            String sentence = "My name is ABC";
            String sentence2 = "Java is a powerful programming language";

/**
 3. Reverse Words in Sentence
 **/
            System.out.println("Reversed Words (Without Java 8): " + reverseWordsWithoutJava8(sentence));
            System.out.println("Reversed Words (With Java 8): " + reverseWordsWithJava8(sentence));
/**
 4. Count Words in a Sentence
 */
            System.out.println("Word Count (Without Java 8): " + countWordsWithoutJava8(sentence));
            System.out.println("Word Count (With Java 8): " + countWordsWithJava8(sentence));

            /**
             5.Count Non-Space Characters
             */
            System.out.println("Non-Space Character Count (Without Java 8): " + countNonSpaceCharacters(str));
            System.out.println("Non-Space Character Count (With Java 8): " + countNonSpaceCharactersJava8(str));
/**
 Counting words without Java 8
 */
            int countWithoutJava8 = countWordsWithoutsJava8(sentence2);
            System.out.println("Word Count (Without Java 8): " + countWithoutJava8);

            // Counting words using Java 8 Streams
            long countWithJava8 = countWordsWithsJava8(sentence2);
            System.out.println("Word Count (With Java 8): " + countWithJava8);

        }


        // 2️⃣ Reverse Words in a Sentence
        private static String reverseWordsWithoutJava8(String str) {
            /**
             * •	✅ .split(" ") → Splits the string into an array of words using space as the delimiter.
             * 👉 Example: "Hello World".split(" ") → ["Hello", "World"]
             * 	•	✅ .trim() → Removes leading and trailing spaces from the string.
             * 👉 Example: "  Hello World  ".trim() → "Hello World"
             */
            String[] words = str.split(" ");
            String rev = "";
            for (int i = words.length - 1; i >= 0; i--) {
                rev += words[i] + " ";
            }
            return rev.trim();
        }

        private static String reverseWordsWithJava8(String str) {
            List<String> words = Arrays.asList(str.split(" "));
            Collections.reverse(words);
            /**
             * 	•	✅ String.join(" ", words) → Joins all elements of the words array or list into a single string, separated by spaces.
             * 👉 Example: String.join(" ", new String[]{"Hello", "World"}) → "Hello World"
             */
            return String.join(" ", words);
        }

        // 3️⃣ Count Words in a Sentence
        private static int countWordsWithoutJava8(String str) {
            str = str.trim(); // Remove leading and trailing spaces
            /**
             * 	•	✅ isEmpty() → Returns true if the string length is 0 (i.e., the string is empty).
             * 👉 Example: "".isEmpty() → true, "abc".isEmpty() → false
             */
            if (str.isEmpty()) return 0;

            int count = 1; // Start with 1 assuming there's at least one word

            for (int i = 0; i < str.length() - 1; i++) {
                // If current character is space and next character is not space, count a new word
                if (str.charAt(i) == ' ' && str.charAt(i + 1) != ' ') {
                    count++;
                }
            }

            return count;
        }

        private static long countWordsWithJava8(String str) {
            return Arrays.stream(str.trim().split("\\s+")).count();
        }

        // 4️⃣ Count Non-Space Characters
        private static int countNonSpaceCharacters(String str) {
            int count = 0;
            for (char c : str.toCharArray()) {
                if (c != ' ') count++;
            }
            return count;
        }

        private static long countNonSpaceCharactersJava8(String str) {
            return str.chars().filter(c -> c != ' ').count();
        }

        // ✅ Without Java 8 - Using a loop
        private static int countWordsWithoutsJava8(String str) {
            str = str.trim(); // Remove leading/trailing spaces
            if (str.isEmpty()) return 0; // Edge case: empty string

            int count = 1;
            for (int i = 0; i < str.length() - 1; i++) {
                if (str.charAt(i) == ' ' && str.charAt(i + 1) != ' ') {
                    count++;
                }
            }
            return count;
        }

        // ✅ With Java 8 - Using Streams
        private static long countWordsWithsJava8(String str) {
            return Arrays.stream(str.trim().split("\\s+")) // Split by multiple spaces
                    .count();
        }
    }

    public static class VowelAndCons {
        public static void main(String[] args) {
            String str = "Test Engin";

            System.out.println("Using Traditional Approach:");
            countVowelsAndConsonants(str);

            System.out.println("\nUsing Java 8 Streams:");
            countVowelsAndConsonantsUsingStreams(str);
        }

        // Traditional Approach (Without Java 8)
        private static void countVowelsAndConsonants(String str) {
            int vowels = 0, consonants = 0;
            String small = str.toLowerCase();
/**
 * ✅ toCharArray()
 *
 * toCharArray() converts a String into a character array (char[]), allowing direct access and manipulation of each character.
 *
 * ⸻
 *
 * 🔹 Example:
 *
 * String str = "Hello";
 * char[] chars = str.toCharArray();  // ['H', 'e', 'l', 'l', 'o']
 *
 *
 * ⸻
 *
 * ✅ Use Case:
 *
 * Useful when you need to:
 * 	•	Traverse each character,
 * 	•	Modify characters,
 * 	•	Perform operations like sorting or frequency count.
 *
 *
 * ✅ indexOf(ch)
 *
 * indexOf(ch) returns the index (position) of the first occurrence of the specified character ch in a string. If the character is not found, it returns -1.
 *
 * ⸻
 *
 * 🔹 Example:
 *
 * String str = "banana";
 * int index = str.indexOf('a');  // Output: 1 (first 'a' is at index 1)
 *
 *
 * ⸻
 *
 * ✅ Use Cases:
 * 	•	Finding the position of a character.
 * 	•	Checking if a character exists (indexOf(ch) != -1).
 * 	•	Useful in parsing, validation, and search operations.
 *
 */
            for (char ch : small.toCharArray()) {
                if (Character.isLetter(ch)) {  // Check if it's a letter
                    if ("aeiou".indexOf(ch) != -1) {
                        vowels++;
                    } else {
                        consonants++;
                    }
                }
            }

            System.out.println("Vowels: " + vowels);
            System.out.println("Consonants: " + consonants);
        }

        // Java 8 Stream-Based Approach
        private static void countVowelsAndConsonantsUsingStreams(String str) {
            long vowels = str.toLowerCase()
                    .chars()
                    .filter(c -> "aeiou".indexOf(c) != -1)
                    .count();

            long consonants = str.toLowerCase()
                    .chars()
                    .filter(c -> Character.isLetter(c) && "aeiou".indexOf(c) == -1)
                    .count();

            System.out.println("Vowels: " + vowels);
            System.out.println("Consonants: " + consonants);
        }
    }

    public static class IndexOfFirstNonRepeatingChar {
        public static void main(String[] args) {
            String str = "loveleetcode";
            System.out.println("Index of first non-repeating character: " + indexOfFirstNonRepeatingChar(str));
        }

        private static int indexOfFirstNonRepeatingChar(String str) {
            Map<Character, Integer> charCount = new LinkedHashMap<>();
            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);
                /**
                 * ✅ getOrDefault(ch, 0)
                 *
                 * map.getOrDefault(ch, 0) returns the value mapped to key ch if it exists in the map, otherwise returns 0 as the default value.
                 *
                 * ⸻
                 *
                 * 🔹 Example:
                 *
                 * Map<Character, Integer> map = new HashMap<>();
                 * int count = map.getOrDefault('a', 0);  // If 'a' not present, returns 0
                 *
                 *
                 * ⸻
                 *
                 * ✅ Use Case:
                 *
                 * Mainly used for frequency counting (e.g., characters, words) without needing to check if the key exists:
                 *
                 * map.put(ch, map.getOrDefault(ch, 0) + 1);
                 *
                 * This ensures:
                 * 	•	If ch is already in the map, increment its count.
                 * 	•	If not, start its count from 1.
                 *
                 */
                charCount.put(ch, charCount.getOrDefault(ch, 0) + 1);
            }
            for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
                if (entry.getValue() == 1) {
                    return str.indexOf(entry.getKey());
                }
            }
            return -1; // No unique character found
        }
    }


    public static class SwapString {
        public static void main(String[] args) {
            String str = "manishankar";

            System.out.println("Using Traditional Approach:");
            System.out.println(swappingTraditional(str));

            System.out.println("\nUsing Java 8 Streams:");
            System.out.println(swappingUsingStreams(str));
        }

        // Traditional Approach (Without Java 8)
        private static String swappingTraditional(String str) {
            if (str == null || str.isEmpty()) {
                return str;
            }

            char[] ch = str.toCharArray();
            for (int i = 0; i < ch.length - 1; i += 2) {
                char temp = ch[i];
                ch[i] = ch[i + 1];
                ch[i + 1] = temp;
            }
            return new String(ch);
        }

        // Java 8 Stream-Based Approach
        private static String swappingUsingStreams(String str) {
            if (str == null || str.isEmpty()) {
                return str;
            }

            char[] ch = str.toCharArray();

            IntStream.range(0, ch.length - 1)
                    .filter(i -> i % 2 == 0) // Process only even indices
                    .forEach(i -> {
                        char temp = ch[i];
                        ch[i] = ch[i + 1];
                        ch[i + 1] = temp;
                    });

            return new String(ch);
        }
    }

    public static class ValidateBracket {
        public static void main(String[] args) {
            String s = "{([])}";
            boolean status = validateStringBracket(s);
            System.out.println(s);
            System.out.println(status);
        }

        private static boolean validateStringBracket(String s) {
            Stack<Character> stack = new Stack<>();
            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);
                switch (ch) {
                    case '}':
                        if (stack.isEmpty() || stack.peek() != '{') return false;
                        stack.pop();
                        break;
                    case ')':
                        if (stack.isEmpty() || stack.peek() != '(') return false;
                        stack.pop();
                        break;
                    case ']':
                        if (stack.isEmpty() || stack.peek() != '[') return false;
                        stack.pop();
                        break;
                    default:
                        stack.push(ch);
                        break;
                }
            }
            return stack.isEmpty();
        }
    }

    public static class SortString {
        public static void main(String[] args) {
            String str = "manishankar";

            // Using Traditional Bubble Sort
            System.out.println("Using Traditional Bubble Sort:");
            System.out.println("Sorted String: " + sortUsingBubbleSort(str));

            // Using Java 8 Streams
            System.out.println("\nUsing Java 8 Stream:");
            System.out.println("Sorted String: " + sortUsingStreams(str));
        }

        // Traditional Bubble Sort Approach
        private static String sortUsingBubbleSort(String str) {
            char[] ch = str.toCharArray();

            // Bubble sort algorithm
            for (int i = 0; i < ch.length - 1; i++) {
                for (int j = 0; j < ch.length - i - 1; j++) {
                    if (ch[j] > ch[j + 1]) {
                        // Swap characters
                        char temp = ch[j];
                        ch[j] = ch[j + 1];
                        ch[j + 1] = temp;
                    }
                }
            }
            return new String(ch);
        }

        // Java 8 Stream Approach
        private static String sortUsingStreams(String str) {
            return str.chars() // Convert string to IntStream
                    .sorted() // Sort characters in ascending order
                    .mapToObj(c -> String.valueOf((char) c)) // Convert back to characters
                    .collect(Collectors.joining()); // Join characters into a string
        }
    }

    public static class SortString2 {
        public static void main(String[] args) {
            String s = "edcab";
            System.out.println(sortingString(s));
        }

        private static String sortingString(String s) {
            char[] charArray = s.toCharArray();
            Arrays.sort(charArray);
            return new String(charArray);
        }
    }

    // ✅ 1. Duplicate Characters in a String (Without Java 8)
    public static class DuplicateShows {
        public static void main(String[] args) {
            String str = "javadeveloper";

            System.out.println("Duplicate characters in the string:");
            printDuplicateCharacters(str);

            System.out.println("\nDuplicate characters using Java 8:");
            findDuplicateCharactersUsingStreams(str);
        }

        private static void printDuplicateCharacters(String str) {
            HashSet<Character> set = new HashSet<>();
            HashSet<Character> duplicates = new HashSet<>();

            for (char ch : str.toCharArray()) {
                if (!set.add(ch)) { // If adding fails, it's a duplicate
                    duplicates.add(ch);
                }
            }
            // Print duplicate characters
            duplicates.forEach(ch -> System.out.print(ch + " "));
        }

        // ✅ 1.1 Duplicate Characters in a String (Using Java 8 Streams)
        private static void findDuplicateCharactersUsingStreams(String str) {
            str.chars()
                    .mapToObj(c -> (char) c)
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                    .entrySet().stream()
                    .filter(entry -> entry.getValue() > 1)
                    .forEach(entry -> System.out.print(entry.getKey() + " "));
        }
    }

    public static class RemoveDuplicate {
        public static void main(String[] args) {
            String str = "aadfgrr";
            System.out.println("Remove Duplicate:" + removeDup(str));
            System.out.println("Remove Duplicate (Java 8 distinct): " + removeDupWithDistinct(str));

        }

        private static String removeDup(String str) {
            StringBuilder sb = new StringBuilder();
            HashSet<Character> set = new HashSet<>();
            for (char ch : str.toCharArray()) {
                if (set.add(ch)) {
                    sb.append(ch);
                }
            }
            return sb.toString();

        }

        private static String removeDupWithDistinct(String str) {
            return str.chars() // IntStream of character codes
                    .mapToObj(c -> (char) c) // Convert to Character
                    .distinct() // Remove duplicates, keeps first occurrence
                    .map(String::valueOf) // Convert each Character to String
                    .collect(Collectors.joining()); // Join to final string
        }
    }

    // ✅ 3. Duplicate Words in a String (With Java 8)
    public static class DuplicateWords {
        public static void main(String[] args) {
            String str = "This is new word is This new word";
            System.out.println("\n\nDuplicate words in the string:");
            findDuplicateWordsJava8(str);
            System.out.println("\n🔁 Duplicate words (Without Java 8):");
            findDuplicateWordss(str);
        }

        private static void findDuplicateWordss(String str) {
            String[] words = str.toLowerCase().replaceAll("[^a-zA-Z ]", "").split("\\s+");

            Map<String, Integer> wordMap = new HashMap<>();

            for (String word : words) {
                if (wordMap.containsKey(word)) {
                    wordMap.put(word, wordMap.get(word) + 1);
                } else {
                    wordMap.put(word, 1);
                }
            }

            for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
                if (entry.getValue() > 1) {
                    System.out.println(entry.getKey() + ": " + entry.getValue());
                }
            }
        }

        private static void findDuplicateWordsJava8(String str) {
            // Convert to lowercase and split words
            String[] words = str.toLowerCase().replaceAll("[^a-zA-Z ]", "").split("\\s+");

            // Count occurrences of each word
            Map<String, Long> wordCount = Arrays.stream(words)
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

            // Print duplicate words
            wordCount.entrySet().stream()
                    .filter(entry -> entry.getValue() > 1)
                    .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));
        }
    }

    public static class FreqOccurency {
        public static void main(String[] args) {
            String str = "aabfdferfde";
            System.out.println("Fre Occ:" + freqOcc(str));
            // With Java 8 Streams
            System.out.println("Character count (With Java 8): " + countCharactersWithJava8(str));
        }

        private static HashMap<Character, Integer> freqOcc(String str) {
            HashMap<Character, Integer> map = new HashMap<>();
            for (char ch : str.toCharArray()) {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
            return map;
        }

        // ✅ With Java 8 Streams
        private static Map<Character, Long> countCharactersWithJava8(String str) {
            return str.chars()
                    .mapToObj(c -> (char) c)  // Convert int to Character
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        }
    }

    public static class FirstOccurrenceManual {
        public static void main(String[] args) {
            String str = "programming";
            char target = 'g';

            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == target) {
                    System.out.println("First occurrence of '" + target + "' is at index: " + i);
                    return;
                }
            }

            System.out.println("Character '" + target + "' not found.");
        }
    }

    public static class OccurrenceOfCharacter {
        public static void main(String[] args) {
            // Declare and Initialize the String and Character
            String str = "aaabaccddee";
            char ch = 'a';

            System.out.println("Using Traditional Approach:");
            System.out.println("Occurrences of '" + ch + "': " + countOccurrences(str, ch));

            System.out.println("\nUsing Java 8 Streams:");
            System.out.println("Occurrences of '" + ch + "': " + countOccurrencesUsingStreams(str, ch));
        }

        // Traditional Approach (Without Java 8)
        private static int countOccurrences(String str, char ch) {
            int count = 0;
            for (char c : str.toCharArray()) {
                if (c == ch) {
                    count++;
                }
            }
            return count;
        }

        // Java 8 Stream-Based Approach
        private static long countOccurrencesUsingStreams(String str, char ch) {
            return str.chars()
                    .filter(c -> c == ch)
                    .count();
        }
    }


    public static class FirstNonRepeatedCharacter {
        public static void main(String[] args) {
            String str = "swiss";

            Optional<Character> firstNonRepeated = str.chars()
                    .mapToObj(c -> (char) c)
                    .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))
                    .entrySet()
                    .stream()
                    .filter(entry -> entry.getValue() == 1)
                    .map(Map.Entry::getKey)
                    .findFirst();

            firstNonRepeated.ifPresent(character -> System.out.println("First non-repeated character: " + character));
        }
    }

    public static class FirstUniqueCharacter {
        public static void main(String[] args) {
            String str = "loveleetcode";
            char result = firstNonRepeatingCharacter(str);
            System.out.println("First Non-Repeating Character: " + (result == '\0' ? "None" : result));
        }

        private static char firstNonRepeatingCharacter(String str) {
            Map<Character, Integer> charCount = new LinkedHashMap<>();

            // Count occurrences of each character
            for (char ch : str.toCharArray()) {
                charCount.put(ch, charCount.getOrDefault(ch, 0) + 1);
            }

            // Find first character with frequency 1
            for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
                if (entry.getValue() == 1) {
                    return entry.getKey();
                }
            }

            return '\0'; // Return null character if no unique char found
        }
    }

    public static class NonRepeatedCharacters {
        public static void main(String[] args) {
            String str = "hello world java";

            System.out.println("Using Java 8 Streams: " + findNonRepeatedUsingStreams(str));
            System.out.println("Without Using Java 8 Streams: " + findNonRepeatedWithoutStreams(str));
        }

        // Method using Java 8 Streams
        private static List<Character> findNonRepeatedUsingStreams(String str) {
            return str.replaceAll("\\s+", "").chars()
                    .mapToObj(c -> (char) c)
                    .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                    .entrySet().stream()
                    .filter(entry -> entry.getValue() == 1)
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());
        }

        // Method without using Java 8 Streams
        private static List<Character> findNonRepeatedWithoutStreams(String str) {
            str = str.replaceAll("\\s+", ""); // Remove spaces
            Map<Character, Integer> frequencyMap = new LinkedHashMap<>();
            List<Character> nonRepeatedChars = new ArrayList<>();

            // Count occurrences of each character
            for (char c : str.toCharArray()) {
                frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
            }

            // Find non-repeated characters
            for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
                if (entry.getValue() == 1) {
                    nonRepeatedChars.add(entry.getKey());
                }
            }

            return nonRepeatedChars;
        }
    }

    public static class FirstNonRepeatedWord {
        public static void main(String[] args) {
            String input = "Java is fun and Java is popular";

            System.out.println("Traditional Approach: " + firstNonRepeatedWordTraditional(input));
            System.out.println("Java 8 Streams Approach: " + firstNonRepeatedWordJava8(input));
        }

        // ✅ Traditional Approach (Using LinkedHashMap)
        public static String firstNonRepeatedWordTraditional(String input) {
            String[] words = input.split("\\s+");
            Map<String, Integer> wordCount = new LinkedHashMap<>();

            // Count occurrences of each word
            for (String word : words) {
                wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
            }

            // Find the first word with count == 1
            for (String word : words) {
                if (wordCount.get(word) == 1) {
                    return word;
                }
            }
            return ""; // No non-repeated word found
        }

        // ✅ Java 8 Streams Approach
        public static String firstNonRepeatedWordJava8(String input) {
            return Arrays.stream(input.split("\\s+"))
                    .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                    .entrySet()
                    .stream()
                    .filter(entry -> entry.getValue() == 1)
                    .map(Map.Entry::getKey)
                    .findFirst()
                    .orElse("");
        }
    }

    public static class StringCompression {
        public static void main(String[] args) {
            String str = "aabcccccaaa";
            String compressed = compressString(str);
            System.out.println("Compressed String: " + compressed);
        }

        private static String compressString(String str) {
            if (str == null || str.isEmpty()) return str;

            StringBuilder compressed = new StringBuilder();
            int count = 1;

            for (int i = 0; i < str.length() - 1; i++) {
                if (str.charAt(i) == str.charAt(i + 1)) {
                    count++;
                } else {
                    compressed.append(str.charAt(i)).append(count);
                    count = 1; // Reset count for the next character
                }
            }
            // Append last character and its count
            compressed.append(str.charAt(str.length() - 1)).append(count);

            // Return the original string if compression is not smaller
            return compressed.length() < str.length() ? compressed.toString() : str;
        }
    }


    public static class LongestSubstringWithKDistinct {
        public static void main(String[] args) {
            String str = "eceba";
            int k = 2;
            System.out.println("Longest substring length: " + lengthOfLongestSubstringKDistinct(str, k));
        }

        public static int lengthOfLongestSubstringKDistinct(String str, int k) {
            if (str == null || k == 0) return 0;

            Map<Character, Integer> map = new HashMap<>();
            int left = 0, maxLen = 0;

            for (int right = 0; right < str.length(); right++) {
                char ch = str.charAt(right);
                map.put(ch, map.getOrDefault(ch, 0) + 1);

                // Shrink the window until we have at most k distinct characters
                while (map.size() > k) {
                    char leftChar = str.charAt(left);
                    map.put(leftChar, map.get(leftChar) - 1);
                    if (map.get(leftChar) == 0) {
                        map.remove(leftChar);
                    }
                    left++;
                }

                // Check for valid window
                if (map.size() == k) {
                    maxLen = Math.max(maxLen, right - left + 1);
                }
            }

            return maxLen;
        }
    }

    public static class Anagram {
        public static void main(String[] args) {
            String str1 = "listen";
            String str2 = "silent";

            // Check without Java 8
            boolean resultWithoutJava8 = isAnagramWithoutJava8(str1, str2);
            System.out.println("Without Java 8: " + (resultWithoutJava8 ? "Anagrams" : "Not Anagrams"));
            // With Java 8 Streams
            boolean resultWithJava8 = isAnagramWithJava8(str1, str2);
            System.out.println("With Java 8: " + (resultWithJava8 ? "Anagrams" : "Not Anagrams"));
        }

        // ✅ Without Java 8 (Using Sorting)
        private static boolean isAnagramWithoutJava8(String str1, String str2) {
            if (str1.length() != str2.length()) {
                return false;
            }

            char[] arr1 = str1.toCharArray();
            char[] arr2 = str2.toCharArray();

            Arrays.sort(arr1);
            Arrays.sort(arr2);

            return Arrays.equals(arr1, arr2);
        }

        private static boolean isAnagramWithJava8(String str1, String str2) {
            if (str1.length() != str2.length()) {
                return false;
            }

            String sortedStr1 = str1.chars()
                    .sorted()
                    .mapToObj(c -> String.valueOf((char) c))
                    .collect(Collectors.joining());

            String sortedStr2 = str2.chars()
                    .sorted()
                    .mapToObj(c -> String.valueOf((char) c))
                    .collect(Collectors.joining());

            return sortedStr1.equals(sortedStr2);
        }
    }

    public static class CountWordsRegex {
        public static void main(String[] args) {
            String str = "This is a sample string.";
            System.out.println("Word count: " + countWords(str));
        }

        private static int countWords(String str) {
            Pattern pattern = Pattern.compile("\\b\\w+\\b");
            Matcher matcher = pattern.matcher(str);
            int count = 0;
            while (matcher.find()) {
                count++;
            }
            return count;
        }
    }

    public static class UniqueCharsBitwise {
        public static void main(String[] args) {
            String str = "abcde";
            System.out.println("Contains unique characters: " + hasUniqueChars(str));
        }

        private static boolean hasUniqueChars(String str) {
            int checker = 0;
            for (char ch : str.toCharArray()) {
                int bitIndex = ch - 'a';
                if ((checker & (1 << bitIndex)) > 0) {
                    return false;
                }
                checker |= (1 << bitIndex);
            }
            return true;
        }
    }

    public static class SmallestSubstringContainingAllChars {
        public static void main(String[] args) {
            String s = "ADOBECODEBANC";
            String t = "ABC";
            System.out.println("Smallest substring: " + smallestSubstring(s, t));
        }

        private static String smallestSubstring(String s, String t) {
            Map<Character, Integer> charCountT = new HashMap<>();
            for (char ch : t.toCharArray()) {
                charCountT.put(ch, charCountT.getOrDefault(ch, 0) + 1);
            }
            Map<Character, Integer> charCountS = new HashMap<>();
            int left = 0, right = 0, minLength = Integer.MAX_VALUE, start = 0;
            int required = charCountT.size();
            int formed = 0;

            while (right < s.length()) {
                char ch = s.charAt(right);
                charCountS.put(ch, charCountS.getOrDefault(ch, 0) + 1);
                if (charCountT.containsKey(ch) && charCountS.get(ch).intValue() == charCountT.get(ch).intValue()) {
                    formed++;
                }

                while (left <= right && formed == required) {
                    ch = s.charAt(left);
                    if (right - left + 1 < minLength) {
                        minLength = right - left + 1;
                        start = left;
                    }
                    charCountS.put(ch, charCountS.get(ch) - 1);
                    if (charCountT.containsKey(ch) && charCountS.get(ch).intValue() < charCountT.get(ch).intValue()) {
                        formed--;
                    }
                    left++;
                }
                right++;
            }
            return minLength == Integer.MAX_VALUE ? "" : s.substring(start, start + minLength);
        }
    }

    public static class MostFrequentCharacter {
        public static void main(String[] args) {
            String str = "hello";
            System.out.println("Most frequent character: " + mostFrequentCharacter(str));
        }

        private static char mostFrequentCharacter(String s) {
            Map<Character, Integer> charCount = new HashMap<>();
            for (char ch : s.toCharArray()) {
                charCount.put(ch, charCount.getOrDefault(ch, 0) + 1);
            }
            char maxChar = s.charAt(0);
            int maxCount = 0;
            for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
                if (entry.getValue() > maxCount) {
                    maxCount = entry.getValue();
                    maxChar = entry.getKey();
                }
            }
            return maxChar;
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

    public static class LongestUniqueSubstring {
        public static void main(String[] args) {
            String s = "pwwkew";
            System.out.println("Longest Substring Length: " + lengthOfLongestSubstring(s));
        }

        /*
        ✅ Explanation of the Algorithm
            1.	Use a Set<Character> to track unique characters in the current window.
            2.	Expand the right pointer while adding new characters to the set.
            3.	If a duplicate character is found, move the left pointer until the substring is unique again.
            4.	Update maxLen to store the maximum length of a substring without repeating characters.

        ✅ Time Complexity: O(n) (Each character is processed at most twice).
        ✅ Space Complexity: O(k) (Where k is the number of unique characters in the string).
         */
        public static int lengthOfLongestSubstring(String s) {
            Set<Character> set = new HashSet<>();
            int left = 0, maxLen = 0;

            for (int right = 0; right < s.length(); right++) {
                char ch = s.charAt(right);

                // If duplicate found, shrink the window from the left
                while (set.contains(ch)) {
                    set.remove(s.charAt(left));
                    left++;
                }

                set.add(ch); // Add current character
                maxLen = Math.max(maxLen, right - left + 1); // Update result
            }

            return maxLen;
        }
    }

    public static class Permutations {
        public static void main(String[] args) {
            String str = "abc";
            List<String> permutations = new ArrayList<>();
            generatePermutations(str, "", permutations);
            System.out.println(permutations);
        }

        /**
         * Let’s walk through the execution of your Permutations code step by step for input: str = "abc".
         * <p>
         * ⸻
         * <p>
         * 🔁 Overall Concept:
         * <p>
         * You are generating all permutations of a string by:
         * •	Taking each character one by one.
         * •	Fixing it as the prefix.
         * •	Recursing on the remaining string.
         * <p>
         * ⸻
         * <p>
         * ✅ Initial Call:
         * <p>
         * generatePermutations("abc", "", permutations)
         * <p>
         * •	str: “abc”
         * •	prefix: “”
         * •	permutations: []
         * <p>
         * ⸻
         * <p>
         * Step-by-step Trace:
         * <p>
         * 🔹 First Level ("abc"):
         * <p>
         * Loop i = 0 to 2 → Fix each character one by one
         * 1.	i = 0
         * •	newPrefix = "a"
         * •	remaining = "bc"
         * •	Call: generatePermutations("bc", "a", permutations)
         * 2.	i = 1
         * •	newPrefix = "b"
         * •	remaining = "ac"
         * •	Call: generatePermutations("ac", "b", permutations)
         * 3.	i = 2
         * •	newPrefix = "c"
         * •	remaining = "ab"
         * •	Call: generatePermutations("ab", "c", permutations)
         * <p>
         * ⸻
         * <p>
         * 🔸 Second Level for "a" + "bc":
         * <p>
         * generatePermutations("bc", "a", permutations)
         * <p>
         * •	Loop over "b", "c"
         * <p>
         * 1.	i = 0
         * •	newPrefix = "ab"
         * •	remaining = "c"
         * •	Call: generatePermutations("c", "ab", permutations)
         * 2.	i = 1
         * •	newPrefix = "ac"
         * •	remaining = "b"
         * •	Call: generatePermutations("b", "ac", permutations)
         * <p>
         * ⸻
         * <p>
         * 🔸 Third Level "ab" + "c" → generatePermutations("c", "ab")
         * •	str: “c”
         * •	prefix: “ab”
         * <p>
         * Only one char → make final call:
         * •	newPrefix = "abc"
         * •	remaining = ""
         * •	Call: generatePermutations("", "abc") → ✅ Base Case → Add "abc" to list
         * <p>
         * ⸻
         * <p>
         * 🔸 Third Level "ac" + "b" → generatePermutations("b", "ac")
         * •	Similar to above → gives "acb"
         * <p>
         * ⸻
         * <p>
         * 🔹 Other Branches:
         * <p>
         * Continue similarly…
         * •	"b" + "ac" → gives "bac", "bca"
         * •	"c" + "ab" → gives "cab", "cba"
         * <p>
         * ⸻
         * <p>
         * 🔚 Final List:
         * <p>
         * [abc, acb, bac, bca, cab, cba]
         * <p>
         * <p>
         * ⸻
         * <p>
         * Summary Tree:
         * <p>
         * ""
         * /     |     \
         * a       b       c
         * /  \     / \     /  \
         * ab  ac   ba  bc  ca  cb
         * |    |    |   |   |   |
         * abc  acb  bac bca cab cba
         * <p>
         * <p>
         * ⸻
         *
         * @param str
         * @param prefix
         * @param permutations
         */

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

    public static class StringRotation {
        public static void main(String[] args) {
            String s1 = "waterbottle";
            String s2 = "erbottlewat";

            boolean result = isRotation(s1, s2);
            System.out.println("Is Rotation? " + (result ? "Yes" : "No"));
        }

        /*
        ✅ Time Complexity: O(n) (substring search).
        ✅ Space Complexity: O(n) (concatenated string).
         */
        private static boolean isRotation(String s1, String s2) {
            if (s1.length() != s2.length() || s1.isEmpty()) {
                return false;
            }
            return (s1 + s1).contains(s2);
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

    //    ### 5. **Check if a String Contains Only Digits**
//            ```java
    public static class IsDigitsOnly {
        public static void main(String[] args) {
            String str = "123456";
            System.out.println("Contains only digits: " + isDigitsOnly(str));
        }

        private static boolean isDigitsOnly(String str) {
            return str.chars().allMatch(Character::isDigit);
        }
    }

    //    ### 6. **Convert a String to a Character Array and Sort It**
//            ```java
    public static class SortCharacters {
        public static void main(String[] args) {
            String str = "java";
            System.out.println("Sorted characters: " + sortCharacters(str));
        }

        private static String sortCharacters(String str) {
            char[] charArray = str.toCharArray();
            java.util.Arrays.sort(charArray);
            return new String(charArray);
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

            System.out.println("\nUsing Java 8 Approach:");
            String result = checkRotationJava8(a, b) ?
                    "Given Strings are rotations of each other" :
                    "Given Strings are not rotations of each other";
            System.out.println(result);
        }

        // Traditional Approach (Without Java 8)
        private static boolean checkRotationTraditional(String a, String b) {
            if (a.length() != b.length()) {
                return false;
            }
            String temp = a + a;
            return temp.contains(b);
        }

        // Java 8 Optimized Approach
        private static boolean checkRotationJava8(String a, String b) {
            return a.length() == b.length() && (a + a).contains(b);
        }
    }

    public static class MostCommonWordFinder {
        public static void main(String[] args) {
            String paragraph = "Bob hit a ball, the hit BALL flew far after it was hit.";
            String[] banned = {"hit"};

            System.out.println("Most Common Word (Traditional): " + mostCommonWordTraditional(paragraph, banned));
            System.out.println("Most Common Word (Java 8): " + mostCommonWordJava8(paragraph, banned));
        }

        public static String mostCommonWordTraditional(String para, String[] banned) {
            Set<String> bannedSet = new HashSet<>(Arrays.asList(banned));
            Map<String, Integer> freq = new HashMap<>();
            String[] words = para.toLowerCase().split("[\\W]+");

            for (String word : words) {
                if (!bannedSet.contains(word)) {
                    freq.put(word, freq.getOrDefault(word, 0) + 1);
                }
            }

            return Collections.max(freq.entrySet(), Map.Entry.comparingByValue()).getKey();
        }

        public static String mostCommonWordJava8(String para, String[] banned) {
            Set<String> bannedSet = new HashSet<>(Arrays.asList(banned));

            return Arrays.stream(para.toLowerCase().split("[\\W]+"))
                    .filter(word -> !bannedSet.contains(word))
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                    .entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .map(Map.Entry::getKey)
                    .orElse("");
        }
    }

    //### 17. **Replace All Occurrences of a Substring**
//            ```java
    public static class ReplaceSubstring {
        public static void main(String[] args) {
            String str = "Hello World, Hello Java";
            String target = "Hello";
            String replacement = "Hi";
            System.out.println("Replaced string: " + replaceSubstring(str, target, replacement));
        }

        private static String replaceSubstring(String str, String target, String replacement) {
            return str.replace(target, replacement);
        }
    }

    //### 19. **Count Palindromic Substrings**
//            ```java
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

    public static class LongestCommonPrefix {
        public static void main(String[] args) {
            String[] words = {"flower", "flow", "flight"};


            System.out.println("Traditional LCP: " + longestCommonPrefixTraditional(words));
            System.out.println("Java 8 LCP: " + longestCommonPrefixJava8(words));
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

        // ✅ Java 8 Streams Approach
        public static String longestCommonPrefixJava8(String[] strs) {
            return Arrays.stream(strs)
                    .reduce((s1, s2) -> {
                        int i = 0;
                        while (i < s1.length() && i < s2.length() && s1.charAt(i) == s2.charAt(i)) i++;
                        return s1.substring(0, i);
                    }).orElse("");
        }
    }

    public static class MinWindowSubstring {
        public static void main(String[] args) {
            String s = "ADOBECODEBANC";
            String t = "ABC";
            System.out.println("Minimum window substring: " + minWindow(s, t));
        }

        private static String minWindow(String s, String t) {
            if (s.length() < t.length()) return "";
            Map<Character, Integer> charCountT = new HashMap<>();
            for (char ch : t.toCharArray()) {
                charCountT.put(ch, charCountT.getOrDefault(ch, 0) + 1);
            }
            Map<Character, Integer> charCountS = new HashMap<>();
            int left = 0, right = 0, minLength = Integer.MAX_VALUE, start = 0;
            int required = charCountT.size();
            int formed = 0;

            while (right < s.length()) {
                char ch = s.charAt(right);
                charCountS.put(ch, charCountS.getOrDefault(ch, 0) + 1);
                if (charCountT.containsKey(ch) && charCountS.get(ch).intValue() == charCountT.get(ch).intValue()) {
                    formed++;
                }

                while (left <= right && formed == required) {
                    ch = s.charAt(left);
                    if (right - left + 1 < minLength) {
                        minLength = right - left + 1;
                        start = left;
                    }
                    charCountS.put(ch, charCountS.get(ch) - 1);
                    if (charCountT.containsKey(ch) && charCountS.get(ch).intValue() < charCountT.get(ch).intValue()) {
                        formed--;
                    }
                    left++;
                }
                right++;
            }
            return minLength == Integer.MAX_VALUE ? "" : s.substring(start, start + minLength);
        }
    }

    //    ### 24. **Convert a String to Uppercase Without Using Built-in Methods**
//            ```java
    public static class ToUpperCase {
        public static void main(String[] args) {
            String str = "Hello World";
            System.out.println("Uppercase string: " + toUpperCase(str));
        }

        private static String toUpperCase(String str) {
            StringBuilder upper = new StringBuilder();
            for (char ch : str.toCharArray()) {
                if (ch >= 'a' && ch <= 'z') {
                    upper.append((char) (ch - 32));
                } else {
                    upper.append(ch);
                }
            }
            return upper.toString();
        }
    }

    //    ### 23. **Convert a String to Lowercase Without Using Built-in Methods**
//            ```java
    public static class ToLowerCase {
        public static void main(String[] args) {
            String str = "Hello World";
            System.out.println("Lowercase string: " + toLowerCase(str));
        }

        private static String toLowerCase(String str) {
            StringBuilder lower = new StringBuilder();
            for (char ch : str.toCharArray()) {
                if (ch >= 'A' && ch <= 'Z') {
                    lower.append((char) (ch + 32));
                } else {
                    lower.append(ch);
                }
            }
            return lower.toString();
        }
    }

    //    ### 21. **Check if a String is a Valid Palindrome (ignoring cases and non-alphanumeric characters)**
//            ```java
    public static class ValidPalindrome {
        public static void main(String[] args) {
            String str = "A man, a plan, a canal: Panama";
            System.out.println("Is valid palindrome: " + isValidPalindrome(str));
        }

        private static boolean isValidPalindrome(String str) {
            String cleaned = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
            return cleaned.equals(new StringBuilder(cleaned).reverse().toString());
        }
    }

    //    ### 20. **Find the Shortest Palindrome String by Adding Characters**
//            ```java
    public static class ShortestPalindrome {
        public static void main(String[] args) {
            String str = "aacecaaa";
            System.out.println("Shortest palindrome: " + shortestPalindrome(str));
        }

        private static String shortestPalindrome(String s) {
            String rev = new StringBuilder(s).reverse().toString();
            String l = s + "#" + rev;
            int[] kmp = buildKMP(l);
            return rev.substring(0, s.length() - kmp[kmp.length - 1]) + s;
        }

        private static int[] buildKMP(String s) {
            int[] lps = new int[s.length()];
            int len = 0;
            int i = 1;
            while (i < s.length()) {
                if (s.charAt(i) == s.charAt(len)) {
                    len++;
                    lps[i] = len;
                    i++;
                } else {
                    if (len != 0) {
                        len = lps[len - 1];
                    } else {
                        lps[i] = 0;
                        i++;
                    }
                }
            }
            return lps;
        }
    }

    //    Generate All Substrings of a String
    public static class AllSubstrings {
        public static void main(String[] args) {
            String str = "abc";
            System.out.println("All substrings: " + generateSubstrings(str));
        }

        private static Set<String> generateSubstrings(String s) {
            Set<String> substrings = new HashSet<>();
            for (int i = 0; i < s.length(); i++) {
                for (int j = i + 1; j <= s.length(); j++) {
                    substrings.add(s.substring(i, j));
                }
            }
            return substrings;
        }
    }

    public static class ReplaceChar {
        public static void main(String[] args) {
            String str = "hello world";
            char oldChar = 'o';
            char newChar = 'a';
            System.out.println("Replaced string: " + replaceChar(str, oldChar, newChar));
        }

        private static String replaceChar(String str, char oldChar, char newChar) {
            return str.replace(oldChar, newChar);
        }
    }

    public static class LongestPrefixSuffix {
        public static void main(String[] args) {
            String str = "ababcdababc";
            System.out.println("Longest prefix suffix: " + longestPrefixSuffix(str));
        }

        // This method finds the longest prefix which is also a suffix in the given string.
        private static String longestPrefixSuffix(String str) {
            int n = str.length();
            String prefixSuffix = "";
            // Iterate through the first half of the string
            for (int i = 0; i < n / 2; i++) {
                /**
                 * In Java, the substring() method is used to extract a portion of a string based on start and end indexes.
                 *
                 * ⸻
                 *
                 * 📌 Syntax
                 *
                 * str.substring(startIndex)
                 *
                 * 	•	Returns substring from startIndex to end of the string.
                 *
                 * str.substring(startIndex, endIndex)
                 *
                 * 	•	Returns substring from startIndex to (endIndex - 1).
                 * 	•	endIndex is exclusive.
                 *
                 * ⸻
                 *
                 * 📦 Example
                 *
                 * String str = "ababcababc";
                 *
                 * // Get substring from index 2 to 5
                 * String part = str.substring(2, 5);  // "abc"
                 *
                 * System.out.println(part);
                 *
                 *
                 * ⸻
                 *
                 * 🔍 Explanation:
                 *
                 * Index:  0 1 2 3 4 5 6 7 8 9
                 * Chars:  a b a b c a b a b c
                 *
                 * 	•	str.substring(2, 5) → characters at index 2, 3, and 4 → “abc”
                 *
                 * ⸻
                 *
                 * ✅ Use Cases
                 *
                 * Operation	Code	Result
                 * From index 0 to 3	str.substring(0, 3)	"aba"
                 * From index 5 to end	str.substring(5)	"ababc"
                 * Last 3 characters	str.substring(str.length()-3)	"abc"
                 *
                 *
                 * ⸻
                 *
                 */
                prefixSuffix = str.substring(0, i + 1);
                // Log the current prefix being evaluated
                System.out.println("Current prefix/suffix: " + prefixSuffix);
            }
            return prefixSuffix;
        }
    }


    public static class PalindromePartitioning {

        public List<List<String>> partition(String s) {
            List<List<String>> result = new ArrayList<>();
            backtrack(0, s, new ArrayList<>(), result);
            return result;
        }

        // 🔁 Backtracking function
        private void backtrack(int start, String s, List<String> currentList, List<List<String>> result) {
            // ✅ Base case: if we've reached the end of the string
            if (start == s.length()) {
                result.add(new ArrayList<>(currentList));
                return;
            }

            // 🔄 Explore every possible partition from 'start' to end
            for (int end = start + 1; end <= s.length(); end++) {
                String substring = s.substring(start, end);

                // 🧪 Check if substring is a palindrome
                if (isPalindrome(substring)) {
                    currentList.add(substring); // Choose
                    backtrack(end, s, currentList, result); // Explore
                    currentList.remove(currentList.size() - 1); // Unchoose (Backtrack)
                }
            }
        }

        // 🔍 Palindrome checker
        private boolean isPalindrome(String str) {
            int left = 0, right = str.length() - 1;
            while (left < right) {
                if (str.charAt(left++) != str.charAt(right--)) return false;
            }
            return true;
        }

        // 🔸 Main for testing
        public static void main(String[] args) {
            PalindromePartitioning pp = new PalindromePartitioning();
            System.out.println(pp.partition("aab"));
        }
    }


/**

 🔎 Execution for Input "aab"
 1.	Call: partition("aab")
 2.	Start backtracking from index 0

 ⸻

 🔁 backtrack(0, “aab”, [], result)
 •	Try "a" → ✅ Palindrome
 •	Add → ["a"]
 •	backtrack(1, “aab”, [“a”], result)

 ⸻

 🔁 backtrack(1, “aab”, [“a”], result)
 •	Try "a" → ✅
 •	Add → ["a", "a"]
 •	backtrack(2, “aab”, [“a”, “a”], result)

 ⸻

 🔁 backtrack(2, “aab”, [“a”, “a”], result)
 •	Try "b" → ✅
 •	Add → ["a", "a", "b"]
 •	backtrack(3, “aab”, [“a”, “a”, “b”], result)
 •	➤ Reached end → Add ["a", "a", "b"] to result ✅

 ⸻

 ⏪ Backtrack to ["a", "a"], remove "b"
 ⏪ Backtrack to ["a"], try "ab" → ❌ Not Palindrome → skip

 ⸻

 🔁 backtrack(0, “aab”, [], result)
 •	Try "aa" → ✅
 •	Add → ["aa"]
 •	backtrack(2, “aab”, [“aa”], result)

 ⸻

 🔁 backtrack(2, “aab”, [“aa”], result)
 •	Try "b" → ✅
 •	Add → ["aa", "b"]
 •	backtrack(3, “aab”, [“aa”, “b”], result)
 •	➤ Reached end → Add ["aa", "b"] to result ✅

 ⸻

 ✅ Final Output

 [
 ["a", "a", "b"],
 ["aa", "b"]
 ]


 ⸻

 📌 Summary
 •	Use backtracking to explore every cut.
 •	At every index, if the substring is a palindrome, continue.
 •	If we reach the end, add current list to result.
 •	Use backtrack (remove last) to explore new options.

 ⸻

 Would you like me to:
 •	Show a tree diagram for the recursion?
 •	Convert this into a visual flow or animation-friendly format?
 •	Or explain how this can be optimized with memoization?
 */
}


