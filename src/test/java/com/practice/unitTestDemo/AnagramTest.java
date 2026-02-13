package com.practice.unitTestDemo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AnagramTest {

    Anagram anagram = new Anagram();

    @Test
    void shouldReturnFalse_whenAnyOneOfTheTwoStrings_isNull(){
        String str1 = "test";
        String str2 = "testing";

        assertNotNull(anagram.isAnagram(str1, str2));
    }

    @Test
    void shouldReturnTrue_whenStrings_areDifferentLength(){
        String str1 = "racecar";
        String str2 = "racecar";

        assertTrue(anagram.isAnagram(str1, str2));
    }

    @Test
    void shouldReturnFalse_whenStrings_areDifferentLength(){
        String str1 = "listen";
        String str2 = "test";

        assertFalse(anagram.isAnagram(str1, str2));
    }

    @Test
    void shouldReturnTrue_whenStrings_areAnagram(){
        String str1 = "listen";
        String str2 = "listen";

        assertTrue(anagram.isAnagram(str1, str2));
    }
}
