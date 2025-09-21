package com.InterviewsQuestionPrc.collections.map;

import java.util.HashMap;
import java.util.Map;

public class Test {
    public static class A{
        public static void main(String[] args) {
            Map<Integer, String> map = new HashMap<>();
            map.put(1,"abc");
            map.put(2,"bcd");
            map.put(3,"cde");
            System.out.println(map);
        }
    }
}
