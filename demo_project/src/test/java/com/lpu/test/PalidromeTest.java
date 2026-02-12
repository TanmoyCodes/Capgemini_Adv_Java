package com.lpu.test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.lpu.day3.palidrome;

public class PalidromeTest {
	@Test
	public void testPalidrome() {
		
//		boolean isPal = palidrome.isPalindrome();
		//Assertions.assertEquals(false, isPal);
		Assertions.assertTrue(palidrome.isPalindrome("ababa"));
	}
}
