package com.InterviewsQuestionPrc.collections.setCollections;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;


/*
Set interface is part of the Java Collections Framework and
represents a collection that does not allow duplicate elements.
 It is derived from the Collection interface, forming part of the collection hierarchy.

 */
/*

The Collection hierarchy for Set is as follows:

java.lang.Object
   |
   +--java.util.Collection (Interface)
           |
           +--java.util.Set (Interface)
                   |
                   +--java.util.HashSet (Class)
                   |
                   +--java.util.LinkedHashSet (Class)
                   |
                   +--java.util.SortedSet (Interface)
                           |
                           +--java.util.NavigableSet (Interface)
                                   |
                                   +--java.util.TreeSet (Class)


Key Characteristics of Set
	1.	No Duplicates: A Set does not allow duplicate elements.
	2.	Unordered: Most implementations do not maintain the order of elements (except for LinkedHashSet and TreeSet).
	3.	Null Values: Set allows a single null element (except for TreeSet).

	Types of Set Implementations

1. HashSet
	•	Characteristics:
	•	Implements the Set interface.
	    It will contains only unique elements,does not maintain insertion order,
	    Not synchronized and not thread safe
	    not allow duplicate value
	    Hashing technique to inject data into database
	•	Hashset internally use  HashMap.
	•	Unordered: Elements are stored based on their hash code, so the order is not guaranteed.
	•	Allows one null element.
	•	Performance:
	•	Constant-time performance for add, remove, and contains.
	•	Code Example:

Set<String> hashSet = new HashSet<>();
hashSet.add("Apple");
hashSet.add("Banana");
hashSet.add("Apple"); // Duplicate, ignored
System.out.println(hashSet); // Output: [Apple, Banana] (Order may vary)

 */


public class SetInJava {
    public static class A {
        public static void main(String[] args) {
            Set<Integer> set = new HashSet<>();
            set.add(12);
            set.add(23);
            set.add(34);
            set.add(54);
            System.out.println("HashSet Not maintain insertion order:" + set);
        }
    }

    public static class B {
        public static void main(String[] args) {
            Set<Integer> set = new HashSet<>(Set.of(12, 23, 34, 54));
            System.out.println("HashSet: " + set);
        }
    }

    public static class C {
        public static void main(String[] args) {
            Set<Integer> set = new LinkedHashSet<>(Set.of(12, 23, 34, 54));
            System.out.println("LinkedHashSet maintain insertion order " + set);
        }
    }

    public static class D {
        public static void main(String[] args) {
            Set<String> set = new HashSet<>();
            set.add("A");
            set.add("B");
            set.add("C");
            set.add("A");
            set.add("C");
            System.out.println("Not allow duplicate Elements:" + set);
        }
    }

//    public static class E {
//        public static void main(String[] args) {
//            Set<String> set = new HashSet<>(Set.of("A", "B", "C", "A", "C"));
//            System.out.println("Not allow duplicate Elements:" + set);
//        }
//    }

    public static class E {
        public static void main(String[] args) {
            Set<String> set = new HashSet<>();
            set.add("A");
            set.add(null);
            set.add("B");
            set.add(null);
            set.add("C");
            System.out.println("Set allow only one null value:" + set);
        }
    }

    // 1.check duplicate elements

    public static class CheckDuplicate {

        public static void main(String[] args) {
            int[] arr = {1, 2, 3, 1, 2, 4, 5};

            System.out.println("Traditional Approach:");
            checkDuplicatesTraditional(arr);

            System.out.println("\nJava 8 Stream Approach:");
            checkDuplicatesJava8(arr);
        }

        // ✅ Method 1: Traditional Approach
        public static void checkDuplicatesTraditional(int[] arr) {
            Set<Integer> set = new HashSet<>();
            for (int i = 0; i < arr.length; i++) {
                if (set.contains(arr[i])) {
                    System.out.println(arr[i] + " is duplicate");
                } else {
                    set.add(arr[i]);
                }
            }
        }

        // ✅ Method 2: Java 8 Streams Approach
        public static void checkDuplicatesJava8(int[] arr) {
            Set<Integer> seen = new HashSet<>();

            Arrays.stream(arr)
                    .filter(n -> !seen.add(n)) // add() returns false if already present
                    .forEach(n -> System.out.println(n + " is duplicate"));
        }

        // 2.remove duplicate elements
        public static class RemoveDuplicate {
            public static void main(String[] args) {
                int arr[] = {1, 2, 3, 1, 2, 4, 5, 6, 6, 3};
                removeDuplicate(arr);
                removeDuplicateJava8(arr);
            }

            private static void removeDuplicateJava8(int[] arr) {
                Arrays.stream(arr)
                        .distinct()
                        .forEach(System.out::println);
            }

            private static void removeDuplicate(int[] arr) {
                Set<Integer> set = new HashSet<>();
                for (int num : arr) {
                    set.add(num);
                }
                System.out.println(set);
            }
        }
        // 3.check duplicate from character
        public static class CheckDuplicate1 {
            public static void main(String[] args) {
                String str = "Java";
                Set<Character> set = new HashSet<>();
                for (char ch : str.toCharArray()) {
                    if (set.contains(ch)) {
                        System.out.println(ch + " is duplicate");
                    } else {
                        set.add(ch);
                    }
                }
            }
        }

        //4. check duplicate elements if present return true else false
        public static class CheckDuplicate2 {
            public static void main(String[] args) {
                int arr[] = {1, 2, 3, 1, 2, 4, 5};

                Boolean result = isDuplicate(arr);
                System.out.println("Results: " + result);
                boolean results = isDuplicateJava8(arr);
                System.out.println("Results Java 8: " + result);


            }

            private static boolean isDuplicate(int[] arr) {
                Set<Integer> set = new HashSet<>();
                for (Integer num : arr) {
                    if (set.contains(num)) {
                        return true;
                    } else {
                        set.add(num);
                    }
                }
                return false;
            }
        }
        private static boolean isDuplicateJava8(int[] arr) {
            Set<Integer> set = new HashSet<>();
            return Arrays.stream(arr)
                    .anyMatch(n -> !set.add(n));  // returns true if add fails (i.e., duplicate)
        }
        //5.how the duplicate given array
        public static class ShowDuplicate {
            public static void main(String[] args) {
                int arr[] = {1, 2, 3, 1, 2, 4, 5, 6, 6, 3};
                showDuplicate(arr);
                showDuplicateJava8(arr);
            }

            private static void showDuplicate(int[] arr) {
                Set<Integer> set = new HashSet<>();
                Set<Integer> duplicates = new HashSet<>();
                for (int num : arr) {
                    if (!set.add(num)) {
                        duplicates.add(num);
                    }
                }
                for (int duplicate : duplicates) {
                    System.out.println(duplicate);
                }
            }
        }

        //Duplicate character from String
        public static class ShowDuplicate1 {
            public static void main(String[] args) {
                String str = "apple is fruits";
                dupCharct(str);
                dupCharctJava8(str);
            }

            private static void dupCharct(String str) {

                Set<Character> set = new HashSet<>();
                Set<Character> duplicates = new HashSet<>();
                for (char ch : str.toCharArray()) {
                    if (ch != ' ') {
                        if (!set.add(ch)) {
                            duplicates.add(ch);
                        }
                    }
                }
                for (char duplicate : duplicates) {
                    System.out.println(duplicate);
                }
            }
        }

        private static void dupCharctJava8(String str) {
            Set<Character> set = new HashSet<>();
            str.chars()
                    .mapToObj(c -> (char) c)
                    .filter(c -> c != ' ')
                    .filter(c -> !set.add(c))
                    .distinct()
                    .forEach(System.out::println);
        }
    }

    private static void showDuplicateJava8(int[] arr) {
        Set<Integer> seen = new HashSet<>();

        Set<Integer> duplicates = Arrays.stream(arr)
                .filter(n -> !seen.add(n))
                .boxed()
                .collect(Collectors.toSet());

        duplicates.forEach(System.out::println);
    }



    public static class RemoveDuplicateUsingArrayList2Java8 {
        public static void main(String[] args) {
            ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 1, 2, 4, 5, 6, 6, 3));
            list.stream().distinct().forEach(System.out::println);
        }
    }

    // String-based duplicate removal examples
    public static class StringDuplicateRemoval {
        public static void main(String[] args) {
            String input = "hello world";
            System.out.println("Original string: " + input);
            System.out.println("After removing duplicates: " + removeDuplicates(input));
            System.out.println("After removing duplicates (Java 8): " + removeDuplicatesJava8(input));
        }

        // Using Set (doesn't preserve order)
        private static String removeDuplicates(String str) {
            Set<Character> set = new HashSet<>();
            StringBuilder result = new StringBuilder();
            for (char c : str.toCharArray()) {
                if (set.add(c)) {
                    result.append(c);
                }
            }
            return result.toString();
        }


        // Using Java 8 streams
        private static String removeDuplicatesJava8(String str) {
            return str.chars()
                    .distinct()
                    .collect(StringBuilder::new,
                            StringBuilder::appendCodePoint,
                            StringBuilder::append)
                    .toString();
        }
    }

    //Distinct Count
    public static class DistinctCount {

        public static void main(String[] args) {
            int arr[] = {1, 2, 3, 1, 2, 4, 5, 6, 6, 3};

            System.out.println("Traditional Distinct Count: " + distinctCountTraditional(arr));
            System.out.println("Java 8 Stream Distinct Count: " + distinctCountJava8(arr));
        }

        // ✅ Method 1: Traditional Approach
        private static int distinctCountTraditional(int[] arr) {
            Set<Integer> set = new HashSet<>();
            for (int num : arr) {
                set.add(num);
            }
            System.out.println("Distinct elements (Traditional): " + set);
            return set.size();
        }

        // ✅ Method 2: Java 8 Stream-based Approach
        private static int distinctCountJava8(int[] arr) {
            Set<Integer> distinct = Arrays.stream(arr)
                    .boxed()
                    .collect(Collectors.toSet());

            System.out.println("Distinct elements (Java 8): " + distinct);
            return distinct.size();
        }
    }
    //Missing Number
    public static class MissingNumber {

        public static void main(String[] args) {
            int[] arr = {1, 2, 4};
            int n = 4;

            System.out.println("Missing Number (Traditional): " + missingNumberTraditional(arr, n));
            System.out.println("Missing Number (Java 8 Stream): " + missingNumberJava8(arr, n));
        }

        // ✅ Method 1: Traditional Approach
        private static int missingNumberTraditional(int[] arr, int n) {
            Set<Integer> set = new HashSet<>();
            for (int num : arr) {
                set.add(num);
            }

            for (int i = 1; i <= n; i++) {
                if (!set.contains(i)) {
                    return i;
                }
            }

            return -1;
        }

        // ✅ Method 2: Java 8 Stream Approach
        private static int missingNumberJava8(int[] arr, int n) {
            Set<Integer> existing = Arrays.stream(arr).boxed().collect(Collectors.toSet());

            return IntStream.rangeClosed(1, n)
                    .filter(i -> !existing.contains(i))
                    .findFirst()
                    .orElse(-1);
        }
    }
    // check if two elements sum to target

    public static class TwoSum {

        public static void main(String[] args) {
            int[] nums = {2, 7, 11, 15};
            int target = 9;

            System.out.println("Two Sum Exists (Boolean): " + twoSumExists(nums, target));

            Optional<int[]> pair = findTwoSum(nums, target);
            if (pair.isPresent()) {
                System.out.println("Two Sum Pair: " + Arrays.toString(pair.get()));
            } else {
                System.out.println("Two Sum Pair: Not found");
            }
        }

        // ✅ Method 1: Returns true/false if such a pair exists (Traditional)
        private static boolean twoSumExists(int[] nums, int target) {
            Set<Integer> set = new HashSet<>();
            for (int num : nums) {
                if (set.contains(target - num)) return true;
                set.add(num);
            }
            return false;
        }

        // ✅ Method 2: Java 8 Optional version that returns the actual pair of values
        private static Optional<int[]> findTwoSum(int[] nums, int target) {
            Set<Integer> seen = new HashSet<>();

            return Arrays.stream(nums)
                    .filter(num -> {
                        if (seen.contains(target - num)) return true;
                        seen.add(num);
                        return false;
                    })
                    .findFirst()
                    .stream()
                    .mapToObj(num -> new int[]{num, target - num})
                    .findFirst();
        }
    }

    //Single Number
    public static class SingleNumber {
        public static void main(String[] args) {
            int[] nums = {2, 2, 1};
            System.out.println("Single Number: " + singleNumber(nums));
            int single = findSingleNumber(nums);
            System.out.println("Single Number: " + single);

        }

        private static int singleNumber(int[] nums) {
            Set<Integer> set = new HashSet<>();
            for (int num : nums) {
                if (set.contains(num)) set.remove(num);
                else set.add(num);
            }
            return set.iterator().next();
        }
        private static int findSingleNumber(int[] nums) {
            return Arrays.stream(nums)
                    .boxed()
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                    .entrySet()
                    .stream()
                    .filter(entry -> entry.getValue() == 1)
                    .map(Map.Entry::getKey)
                    .findFirst()
                    .orElse(-1); // or throw an exception if preferred
        }
    }

    //Are Disjoint
    public static class AreDisjoint {
        public static void main(String[] args) {
            int[] nums1 = {1, 2, 3};
            int[] nums2 = {4, 5, 6};
            System.out.println("Are Disjoint: " + areDisjoint(nums1, nums2));
        }

        private static boolean areDisjoint(int[] nums1, int[] nums2) {
            Set<Integer> set = new HashSet<>();
            for (int num : nums1) set.add(num);
            for (int num : nums2) if (set.contains(num)) return false;
            return true;
        }

        //Find Disappeared Number

        public static class FindDisappearedNumber {

            public static void main(String[] args) {
                int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};

                System.out.println("Traditional: " + findDisappearedNumbersTraditional(nums));
                System.out.println("Java 8 Streams: " + findDisappearedNumbersJava8(nums));
            }

            // ✅ Method 1: Traditional Approach
            private static String findDisappearedNumbersTraditional(int[] nums) {
                Set<Integer> set = new HashSet<>();
                for (int num : nums) set.add(num);

                StringBuilder result = new StringBuilder();
                for (int i = 1; i <= nums.length; i++) {
                    if (!set.contains(i)) result.append(i).append(" ");
                }
                return result.toString();
            }

            // ✅ Method 2: Java 8 Stream-based Approach
            private static String findDisappearedNumbersJava8(int[] nums) {
                Set<Integer> existing = Arrays.stream(nums)
                        .boxed()
                        .collect(Collectors.toSet());

                return IntStream.rangeClosed(1, nums.length)
                        .filter(i -> !existing.contains(i))
                        .mapToObj(String::valueOf)
                        .collect(Collectors.joining(" "));
            }
        }
        //Smallest Missing Positive
        public static class SmallestMissingPositive {
            public static void main(String[] args) {
                int[] nums = {1, 2, 0};
                System.out.println("Smallest Missing Positive: " + smallestMissingPositive(nums));
                System.out.println("Smallest Missing Positive: " + smallestMissingPositivejava8(nums));

            }

            private static int smallestMissingPositive(int[] nums) {
                Set<Integer> set = new HashSet<>();
                for (int num : nums) if (num > 0) set.add(num);
                int missing = 1;
                while (set.contains(missing)) missing++;
                return missing;
            }
            private static int smallestMissingPositivejava8(int[] nums) {
                Set<Integer> positiveSet = Arrays.stream(nums)
                        .filter(n -> n > 0)
                        .boxed()
                        .collect(Collectors.toSet());

                return IntStream.iterate(1, i -> i + 1)
                        .filter(i -> !positiveSet.contains(i))
                        .findFirst()
                        .orElse(1); // fallback (though logically unreachable)
            }
        }

        //Common Elements

        public static class CommonElements {

            public static void main(String[] args) {
                int[] nums1 = {1, 2, 3};
                int[] nums2 = {1, 1, 2};

                System.out.println("Traditional: " + commonElementsTraditional(nums1, nums2));
                System.out.println("Java 8 Streams: " + commonElementsJava8(nums1, nums2));
            }

            // ✅ Method 1: Traditional Approach
            private static String commonElementsTraditional(int[] nums1, int[] nums2) {
                Set<Integer> set = new HashSet<>();
                for (int num : nums1) {
                    set.add(num);
                }

                Set<Integer> result = new LinkedHashSet<>();
                for (int num : nums2) {
                    if (set.contains(num)) {
                        result.add(num); // ensures uniqueness
                    }
                }

                return result.stream()
                        .map(String::valueOf)
                        .collect(Collectors.joining(" "));
            }

            // ✅ Method 2: Java 8 Stream Approach
            private static String commonElementsJava8(int[] nums1, int[] nums2) {
                Set<Integer> set1 = Arrays.stream(nums1)
                        .boxed()
                        .collect(Collectors.toSet());

                return Arrays.stream(nums2)
                        .filter(set1::contains)
                        .distinct()
                        .mapToObj(String::valueOf)
                        .collect(Collectors.joining(" "));
            }
        }

        //Common Characters
        public static class CommonCharacters {
            public static void main(String[] args) {
                String s1 = "abc";
                String s2 = "deaf";
                System.out.println("Common Characters: " + commonCharacters(s1, s2));
            }

            private static String commonCharacters(String s1, String s2) {
                Set<Character> set = new HashSet<>();
                for (char c : s1.toCharArray()) set.add(c);
                StringBuilder result = new StringBuilder();
                for (char c : s2.toCharArray()) if (set.contains(c)) result.append(c);
                return result.toString();
            }
        }

        //Union,Subset,Intersection,SymmetricDiference
        public static class UnionSubsetIntersectionSymmetricDifference {
            public static void main(String[] args) {
                // Test Case 1: Simple case with some overlapping
                System.out.println("Test Case 1:");
                int[] nums1 = {1, 2, 3, 4, 5};
                int[] nums2 = {4, 5, 6, 7, 8};
                runSetOperations(nums1, nums2);

                // Test Case 2: No common elements
                System.out.println("\nTest Case 2:");
                int[] nums3 = {1, 2, 3};
                int[] nums4 = {4, 5, 6};
                runSetOperations(nums3, nums4);

                // Test Case 3: One array is subset of another
                System.out.println("\nTest Case 3:");
                int[] nums5 = {1, 2, 3, 4, 5};
                int[] nums6 = {2, 3, 4};
                runSetOperations(nums5, nums6);
            }

            private static void runSetOperations(int[] set1, int[] set2) {
                System.out.println("Set 1: " + Arrays.toString(set1));
                System.out.println("Set 2: " + Arrays.toString(set2));
                System.out.println("Union: " + union(set1, set2));
                System.out.println("Is Set2 subset of Set1? " + subset(set1, set2));
                System.out.println("Intersection: " + intersection(set1, set2));
                System.out.println("Symmetric Difference: " + symmetricDifferences(set1, set2));
            }


            private static String union(int[] nums1, int[] nums2) {
                Set<Integer> set = new HashSet<>();
                for (int num : nums1) set.add(num);
                for (int num : nums2) set.add(num);
                return set.toString();
            }

            private static boolean subset(int[] nums1, int[] nums2) {
                Set<Integer> set = new HashSet<>();
                for (int num : nums1) set.add(num);
                for (int num : nums2) if (!set.contains(num)) return false;
                return true;
            }

            private static String intersection(int[] nums1, int[] nums2) {
                Set<Integer> set = new HashSet<>();
                for (int num : nums1) set.add(num);
                Set<Integer> result = new HashSet<>();
                for (int num : nums2) if (set.contains(num)) result.add(num);
                return result.toString();
            }

            private static String symmetricDifferences(int[] nums1, int[] nums2) {
                Set<Integer> set = new HashSet<>();
                for (int num : nums1) set.add(num);
                for (int num : nums2) set.remove(num);
                return set.toString();
            }
        }
    }
    public static class UnionSubsetIntersectionSymmetricDifference {
        public static void main(String[] args) {
            // Test Case 1: Simple case with some overlapping
            System.out.println("Test Case 1:");
            int[] nums1 = {1, 2, 3, 4, 5};
            int[] nums2 = {4, 5, 6, 7, 8};
            runSetOperations(nums1, nums2);

            // Test Case 2: No common elements
            System.out.println("\nTest Case 2:");
            int[] nums3 = {1, 2, 3};
            int[] nums4 = {4, 5, 6};
            runSetOperations(nums3, nums4);

            // Test Case 3: One array is subset of another
            System.out.println("\nTest Case 3:");
            int[] nums5 = {1, 2, 3, 4, 5};
            int[] nums6 = {2, 3, 4};
            runSetOperations(nums5, nums6);
        }

        private static void runSetOperations(int[] set1, int[] set2) {
            System.out.println("Set 1: " + Arrays.toString(set1));
            System.out.println("Set 2: " + Arrays.toString(set2));
            System.out.println("Union: " + union(set1, set2));
            System.out.println("Is Set2 subset of Set1? " + isSubset(set1, set2));
            System.out.println("Intersection: " + intersection(set1, set2));
            System.out.println("Symmetric Difference: " + symmetricDifference(set1, set2));
        }

        private static Set<Integer> union(int[] nums1, int[] nums2) {
            return Stream.concat(
                    Arrays.stream(nums1).boxed(),
                    Arrays.stream(nums2).boxed()
            ).collect(Collectors.toSet());
        }

        private static boolean isSubset(int[] nums1, int[] nums2) {
            Set<Integer> set1 = Arrays.stream(nums1).boxed().collect(Collectors.toSet());
            return Arrays.stream(nums2).allMatch(set1::contains);
        }

        private static Set<Integer> intersection(int[] nums1, int[] nums2) {
            Set<Integer> set1 = Arrays.stream(nums1).boxed().collect(Collectors.toSet());
            return Arrays.stream(nums2)
                    .filter(set1::contains)
                    .boxed()
                    .collect(Collectors.toSet());
        }

        private static Set<Integer> symmetricDifference(int[] nums1, int[] nums2) {
            Set<Integer> set1 = Arrays.stream(nums1).boxed().collect(Collectors.toSet());
            Set<Integer> set2 = Arrays.stream(nums2).boxed().collect(Collectors.toSet());

            // Elements in set1 but not in set2
            Set<Integer> difference1 = set1.stream()
                    .filter(num -> !set2.contains(num))
                    .collect(Collectors.toSet());

            // Elements in set2 but not in set1
            Set<Integer> difference2 = set2.stream()
                    .filter(num -> !set1.contains(num))
                    .collect(Collectors.toSet());

            // Combine both differences
            return Stream.concat(difference1.stream(), difference2.stream())
                    .collect(Collectors.toSet());
        }
    }
    //Longest Substring Without Repeating Characters
    public static class LongestSubstringWithoutRepeatingCharacters {
        public static void main(String[] args) {
            String s = "abcabcbb";
            System.out.println("Longest substring without repeating characters: " + lengthOfLongestSubstring(s));
            System.out.println("Longest substring without repeating characters Java 8: " + lengthOfLongestSubstringJava8(s));

        }


        public static int lengthOfLongestSubstring(String s) {
            int n = s.length();

            // HashSet to store unique characters in current window
            Set<Character> set = new HashSet<>();

            int maxLength = 0; // To store result
            int left = 0;      // Left pointer of the window

            // Right pointer of the window
            for (int right = 0; right < n; right++) {

                // If character at 'right' already in the set, shrink window from left
                while (set.contains(s.charAt(right))) {
                    // Remove the leftmost character
                    set.remove(s.charAt(left));
                    left++; // Move left pointer forward
                }

                // Add current character to set
                set.add(s.charAt(right));

                // Update maxLength if current window is larger
                maxLength = Math.max(maxLength, right - left + 1);
            }

            return maxLength;
        }

    }
    private static int lengthOfLongestSubstringJava8(String s) {
        if (s == null || s.isEmpty()) return 0;

        return IntStream.range(0, s.length())
                .mapToObj(i -> {
                    Set<Character> seen = new HashSet<>();
                    return IntStream.range(i, s.length())
                            .filter(j -> !seen.contains(s.charAt(j)))
                            .peek(j -> seen.add(s.charAt(j)))
                            .count();
                })
                .max(Long::compare)
                .orElse(0L)
                .intValue();
    }
}

