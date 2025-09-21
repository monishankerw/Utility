package com.InterviewsQuestionPrc.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicate {
    public static void main(String[] args) {
        List<Integer>num =Arrays.asList(1,2,3,4,2,1,3,2,1);
        List<Integer>remDuplicate=num.stream().distinct().collect(Collectors.toList());
        System.out.println(remDuplicate);
    }
}
