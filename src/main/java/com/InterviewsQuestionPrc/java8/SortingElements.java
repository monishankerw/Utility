package com.InterviewsQuestionPrc.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortingElements {
    public static void main(String[] args) {
        List<Integer> num = Arrays.asList(1, 2, 3, 4, 2, 1, 3, 2, 1);
        //accending
        num.stream().sorted().collect(Collectors.toList()).forEach(System.out::println);
        //decending
        num.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList()).forEach(System.out::println);
        //second highest number
        num.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().ifPresent(System.out::println);
    }
}
