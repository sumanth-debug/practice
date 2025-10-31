package org.example;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class PrintAll {

    public static List<String> getAllUpperCase(List<String> list){
        return list.stream().map(String::toUpperCase).sorted(Comparator.naturalOrder()).collect(Collectors.toList());
    }

    public static List<Integer> evenNum(List<Integer> list){
        return list.stream().filter(n -> n%2 ==0).collect(Collectors.toList());

//
//
//
    }
    public static void main(String[] args) {

     //   String str="java is a programing language";

//
//        int [ ] arr={1,2,3,4,5,6,7,8,};
//        Stream<String> stream=Arrays.stream(String[]{"A,B"});
//
//        List<Character> reverse=str.chars().mapToObj(n -> (char)n).sorted(Comparator.naturalOrder()).collect(Collectors.toList());
//
//       System.out.println(reverse);

        System.out.println(PrintAll.evenNum( Arrays.asList(1,2,3,4,5,6,7,8,9,0)));

        System.out.println(PrintAll.getAllUpperCase(Arrays.asList("john","arun")));
//
      //   List<Integer> integer=List.of(11,2,3,4,5,6,8,9);

//        List<Integer> max=integer.stream()
//                .max( Integer ::compareTo)
//                .stream().collect(Collectors.toList());
//
//        System.out.println(max);

//        integer.forEach(e -> System.out.println(e));
//
//        List<Integer> evenNum=integer.stream().
//                filter(e ->e%2 ==0).collect(Collectors.toList());
//        System.out.println(evenNum);
//
//List<String> names=List.of("java","python","devops");
//
//List<String> uppercase=names.stream()
//        .map(String :: toUpperCase).collect(Collectors.toList());
//
//System.out.println(uppercase);

//        int sum=integer.stream().mapToInt(Integer :: intValue).sum();
//        System.out.println(sum);



    }
}
