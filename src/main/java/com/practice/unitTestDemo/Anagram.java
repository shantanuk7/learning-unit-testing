package com.practice.unitTestDemo;

import java.util.Arrays;

public class Anagram {

    public String str1;
    public String str2;

    public boolean isAnagram(String str1, String str2){

        if (str1.length() != str2.length()) {
            return false;
        };

        char[] s1Array = str1.toCharArray();
        char[] s2Array = str2.toCharArray();

        Arrays.sort(s1Array);
        Arrays.sort(s2Array);

        return Arrays.equals(s1Array, s2Array);
    }
}
