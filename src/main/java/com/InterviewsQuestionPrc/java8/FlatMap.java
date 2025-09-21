package com.InterviewsQuestionPrc.java8;

import java.util.Arrays;
import java.util.List;

public class FlatMap {
    public static void main(String[] args) {
        List<List<Integer>> nestedLists=Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6), Arrays.asList(7, 8, 9));
        nestedLists.stream().flatMap(List::stream).forEach(System.out::println);
        //flatMap() is used for flattening the nested list
        //merge and remove duplicate
        nestedLists.stream().flatMap(List::stream).distinct().forEach(System.out::println);
    }
}
