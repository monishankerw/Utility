package com.InterviewsQuestionPrc.java8;

import java.util.Arrays;
import java.util.List;

public class ReduceMethod {
    public static class SumOfNumber{
        public static void main(String[] args) {
            List<Integer> num = Arrays.asList(1, 2, 3, 4, 5, 6);
            List<String>str=Arrays.asList("apple", "banana", "cherry", "date", "elderberry");
            System.out.println("Sum of number:" + sumOfNumber(num));
            System.out.println("Sum Of Even Number:" + sumOfEvenNumber(num));
            System.out.println("Longest String:"+longestString(str));
        }


        private static String sumOfNumber(List<Integer> num) {
            return num.stream().reduce(0,(a,b)->a+b).toString();
            }
        private static String sumOfEvenNumber(List<Integer> num) {
            return num.stream().filter(x->x%2==0).reduce(0,(a,b)->a+b).toString();
        }
        private static String longestString(List<String> str) {
            return str.stream().reduce((x,y)->x.length()>y.length()?x:y).get();
        }


    }
    }
