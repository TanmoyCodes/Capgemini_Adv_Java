package com.lpu.test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.lpu.jdbc.Calculator;

public class calculator 
{
		@Test
		
		public void testAdd()
		{
		Calculator c = new Calculator();
		int add = c.add(4, 5);
		Assertions.assertEquals(9, add);
		}
}
