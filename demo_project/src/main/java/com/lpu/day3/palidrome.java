package com.lpu.day3;

public class palidrome {
	public static boolean isPalindrome(String a) {
	    //String a = "abc";

	    int left = 0;
	    int right = a.length() - 1;

	    while (left < right) {
	        if (a.charAt(left) != a.charAt(right)) {
	            return false;
	        }
	        left++;
	        right--;
	    }
	    return true;
	}

}

