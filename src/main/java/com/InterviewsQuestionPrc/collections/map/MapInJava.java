package com.InterviewsQuestionPrc.collections.map;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MapInJava {
    public static class FreqOccs{
        public static void main(String[] args) {
            int[]arr={1,2,3,1,3,2,4,5,6,4};
           Map<Integer,Integer> map =frequeceOccs(arr);
            System.out.println("Freq Occs:"+map);
            Map<Integer, Long> maps =frequeceOccsJava8(arr);
            System.out.println("Freq Occs:"+maps);
            String str="treeqwerq";
            Map<Character,Integer> map1=frequecwweOccs(str);
            System.out.println("Freq Occs of Charcters:"+map1);
            Map<Character,Long> map2=frequecwweOccsJava8(str);
            System.out.println("Freq Occs of Charcters:"+map2);
        }



        private static Map<Integer, Integer> frequeceOccs(int[] arr) {
            Map<Integer, Integer> map = new HashMap<>();
            for(int num:arr){
                map.put(num,map.getOrDefault(num,0)+1);
            }
            return map;
        }
    }
    private static Map<Integer, Long> frequeceOccsJava8(int[] arr) {
        return Arrays.stream(arr).boxed().collect(Collectors.groupingBy(x->x,Collectors.counting()));
    }

    private static Map<Character, Integer> frequecwweOccs(String str) {
        Map<Character, Integer> map = new HashMap<>();
    for (char c:str.toCharArray()){
    map.put(c,map.getOrDefault(c,0)+1);
    }
    return map;
    }
    private static Map<Character, Long> frequecwweOccsJava8(String str) {
        return str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
    }
public static class FreqOccWords{
    public static void main(String[] args) {
        String text="Test I Test My Test abc prq";
        Map<String,Integer> map=freqWordOcc(text);
        System.out.println("Word Frequencies:"+map);
        Map<String,Long> map1=freqWordOccJava8(text);
        System.out.println("Word Frequencies java 8:"+map1);
    }


    private static Map<String, Integer> freqWordOcc(String text) {
        String[] words = text.toLowerCase().split("\\s+");
        Map<String,Integer>map=new HashMap<>();
        for (String word:words){
            map.put(word,map.getOrDefault(word,0)+1);
        }
        return map;
    }
}
    private static Map<String, Long> freqWordOccJava8(String text) {
        return Arrays.stream(text.toLowerCase().split("\\s+")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
    }
public static class FreqOccChars{
    public static void main(String[] args) {
        char[] ch={'a','a','c','d','e','f'};
        Map<Character,Integer> map=charFreq(ch);
        System.out.println("Char Frequencies:"+map);
        Map<Character,Integer> maps=charFreqJsava8(ch);
        System.out.println("Char Frequencies java8:"+maps);
    }



    private static Map<Character, Integer> charFreq(char[] ch) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : ch) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

        return map; // ✅ Return the frequency map
    }
}
    private static Map<Character, Integer> charFreqJsava8(char[] ch) {
        return new String(ch).chars() // creates IntStream of char codes
                .mapToObj(c -> (char) c) // convert int to Character
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.collectingAndThen(Collectors.counting(), Long::intValue)
                ));
    }
    public static class MostFreqElem{
        public static void main(String[] args) {
            int[]arr={1,2,2,2,3,1,3,2,4,5,6,4};
            int freqElem=freqElems(arr);
            System.out.println("Most Frequent Element:"+freqElem);
            int freqElemJava8=freqElemsJava8(arr);
            System.out.println("Most Frequent Element:"+freqElemJava8);
        }



        private static int freqElems(int[] arr) {
            Map<Integer,Integer>map=new HashMap<>();
            for(int num:arr){
                map.put(num,map.getOrDefault(num,0)+1);
            }
            int mostFreq=-1,maxCount=0;
            for(Map.Entry<Integer,Integer>entry:map.entrySet()){
                if(entry.getValue()>maxCount){
                    mostFreq=entry.getKey();
                    maxCount=entry.getValue();
                }
            }
            return mostFreq;
        }
    }
    private static int freqElemsJava8(int[] arr) {
        return Arrays.stream(arr).boxed().collect(Collectors.groupingBy(x->x,Collectors.counting())).
                entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();}
}
