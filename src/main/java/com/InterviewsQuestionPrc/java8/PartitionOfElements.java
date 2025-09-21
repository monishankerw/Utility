package com.InterviewsQuestionPrc.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitionOfElements {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6);
       Map<Boolean, List<Integer>> partitioned = list.stream().collect(Collectors.partitioningBy(x->x%2==0));
       //partitioningBy() is used for partitioning the elements into two groups
        System.out.println("Even Number:"+partitioned.get(true));
        System.out.println("Odd Number:"+partitioned.get(false));
    }
}
