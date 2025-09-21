package com.InterviewsQuestionPrc;

import java.util.HashSet;
import java.util.Set;

public class Practices {
    public static void main(String[] args) {
        String str="programming";
        System.out.println("Original: "+str);
        System.out.println("After removing duplicates: "+removeDuplicatess(str));
        System.out.println("After removing duplicates: "+removeDuplicatessjava8(str));

    }


    private static String removeDuplicatess(String str) {
        Set<Character> set=new HashSet<>();
        StringBuilder result=new StringBuilder();
        for(char ch:str.toCharArray()){
            if(set.add(ch)){
                result.append(ch);
        }
    }
        return result.toString();
    }
    private static String removeDuplicatessjava8(String str) {
        return str.chars()
                .distinct()
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString();
    }
public static class Union{
    public static void main(String[] args) {
        int arr1[]={1,2,3,4,5};
        int arr2[]={4,5,6,7,8};
        System.out.println("Union of the two arrays is: "+unions(arr1,arr2));
        System.out.println("Subset of the two arrays is: "+subsets(arr1,arr2));
        System.out.println("Intersection of the two arrays is: "+interssectionss(arr1,arr2));
    }



    private static String unions(int[] arr1, int[] arr2) {
        Set<Integer> set=new HashSet<>();
        for(int num:arr1){
            set.add(num);
        }
        for (int num : arr2){
            set.add(num);
        }
        return set.toString();
    }
}
//arr2 all elements fount arr1
    private static boolean subsets(int[] arr1, int[] arr2) {
        Set<Integer> set=new HashSet<>();
        for(int num:arr1){
            set.add(num);
        }
        for(int num:arr2){
            if(!set.contains(num)){
                return false;
            }
        }
        return true;
    }
    private static String interssectionss(int[] arr1, int[] arr2) {
        Set<Integer> set=new HashSet<>();
        for(int num:arr1){
            set.add(num);
        }
        Set<Integer> result=new HashSet<>();
        for(int num:arr2){
            if(set.contains(num)){
                result.add(num);
            }
        }
        return result.toString();
    }

}
