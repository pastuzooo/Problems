package org.pastuzo.leetcode;

public class FindTheDifference_389 {
    public static char findTheDifference(String s, String t) {
        StringBuilder result = new StringBuilder(t);

        for (char ch : s.toCharArray()){
            result.deleteCharAt(result.indexOf(String.valueOf(ch)));
        }
        return result.charAt(0);
    }

    public static void main(String[] args) {
        System.out.println(findTheDifference("abc", "abc"));
    }
}

/*
s: [a, b, c]
t: [e, a, b, c]
 */