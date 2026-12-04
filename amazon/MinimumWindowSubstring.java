package amazon;

import java.io.*;
import java.util.*;

class MinimumWindowSubstring {

    public String minWindow(String s, String t) {
        if (s.length() < t.length())
            return "";
        int lettersCount[] = new int[127];
        Arrays.fill(lettersCount,0);
        for (char c : t.toCharArray()) {
            lettersCount[c]--;
        }
        int left = 0;
        int count = 0;
        int size = Integer.MAX_VALUE;
        int resultleft = -1,resultRight=-1;
        for (int right = 0; right < s.length()&&left<=right; right++) {
            if(lettersCount[s.charAt(right)]<0){
                count++;
            }

            lettersCount[s.charAt(right)]++;

            while(count == t.length()){
                if(size>right-left+1){
                    size = right-left+1;
                    resultleft = left;
                    resultRight = right;   
                }
                lettersCount[s.charAt(left)]--;
                if(lettersCount[s.charAt(left)]<0){
                    count--;
                }
                left++;
            }
        }

        if(size == Integer.MAX_VALUE) return "";

        return s.substring(resultleft,resultRight+1);
    }

    public static void main(String[] args) {
        MinimumWindowSubstring sol = new MinimumWindowSubstring();

        System.out.println(sol.minWindow(
                "ADOBECODEBANC", "ABC")); // BANC

        System.out.println(sol.minWindow(
                "a", "a")); // a

        System.out.println(sol.minWindow(
                "a", "aa")); // ""

        System.out.println(sol.minWindow(
                "AAABBC", "AABC")); // AABBC

        System.out.println(sol.minWindow(
                "abc", "xyz")); // ""

        System.out.println(sol.minWindow(
                "aa", "aa")); // aa

        System.out.println(sol.minWindow(
                "aAbBc", "AB")); // ""
    }
}
