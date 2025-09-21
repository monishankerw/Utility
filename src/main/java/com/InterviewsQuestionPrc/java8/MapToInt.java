package com.InterviewsQuestionPrc.java8;

import java.util.*;

public class MapToInt {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 5, 4);
        List<String> word = Arrays.asList("aaas", "dwwq", "fwewr", "fds");

        // Map words to their lengths
        word.stream().mapToInt(String::length)
                .forEach(length -> System.out.println("Length: " + length));

        // Sum of elements
        int sum = list.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Sum: " + sum);

        // Min and max values
        list.stream().mapToInt(x -> x).min()
                .ifPresent(min -> System.out.println("Min: " + min));

        list.stream().mapToInt(x -> x).max()
                .ifPresent(max -> System.out.println("Max: " + max));

        // Average of even numbers
        list.stream().filter(x -> x % 2 == 0).mapToInt(x -> x).average()
                .ifPresent(avg -> System.out.println("Average: " + avg));

        // Count of numbers divisible by 3
        long count = list.stream().mapToInt(x -> x).filter(x -> x % 3 == 0).count();
        System.out.println("Count: " + count);

        // Remove duplicates from an array
        int[] arr = {1, 2, 3, 4, 5, 5, 3, 2, 6, 7};
        int[] uniqueArray = Arrays.stream(arr).distinct().toArray();
        System.out.println("Unique Elements: " + Arrays.toString(uniqueArray));


        // Convert a list of numbers to ASCII characters
        List<Integer> list1 = Arrays.asList(54, 65, 34, 75, 87);
        list1.stream().mapToInt(x -> x).mapToObj(c -> (char) c)
                .forEach(c -> System.out.println("Char: " + c));
    }
}