package com.InterviewsQuestionPrc.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StartWith {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("1212", "2313", "1234", "4321", "1234");
        List<String> a=list.stream().filter(x->x.startsWith("1")).collect(Collectors.toList());
        System.out.println(a);
    }
}
