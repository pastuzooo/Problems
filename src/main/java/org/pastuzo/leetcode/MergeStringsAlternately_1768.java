package org.pastuzo.leetcode;

public class MergeStringsAlternately_1768 {
    public static String mergeAlternately(String word1, String word2) {
        StringBuilder builder = new StringBuilder();
        while(!word1.isEmpty() && !word2.isEmpty()){
            builder.append(word1.charAt(0)).append(word2.charAt(0));
            word1 = word1.substring(1);
            word2 = word2.substring(1);
        }
        builder.append(word1).append(word2);
        return builder.toString();
    }

    public static void main(String[] args) {
        System.out.println(MergeStringsAlternately_1768.mergeAlternately("135","24678"));
    }
}
