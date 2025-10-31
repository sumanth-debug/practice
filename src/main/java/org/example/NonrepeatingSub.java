//package org.example;
//
//import java.util.*;
//import java.util.regex.Matcher;
//
//public class LongestSubstringWithOutRepeating {
//
//    public static void main(String[] args) {
//
//        String s = "abcabcbb";
//        System.out.println("Input;" + s);
//        System.out.println("lentgh Of LongestSubstring with out Repeating Characters;" + lentghOfLongestSubstring(s));
//
//
//        public static int lentghOfLongestSubstring(String s){
//
//            Map< Character,Integer> map = new HashMap<>();
//            int maxLength = 0;
//            int start = 0;
//
//            for ( int end = 0; end < s.length(); end++){}
//            char currentCharc = s.charAt();
//
//            if(map.containsKey(currentCharc) && map.get(currentCharc) >= start){
//                start = map.get(currentCharc) +1;
//            }
//            map.put(currentCharc, end);
//            maxLength = Math.max(maxLength,end - start + 1);
//        }
//        return maxLength;
//    }
//}
