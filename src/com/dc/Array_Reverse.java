package com.dc;

import java.util.Arrays;

public class Array_Reverse {
	public static void main(String[] args) {
		int a [] = {1,2,3,4};
		int b[] = new int [a.length];
		int index=0;

		for(int i = a.length-1;i>=0;i--) {
			b[index] = a[i];
			index++;

		}
		System.out.println("Reversed Array : " +Arrays.toString(b));
	}
}
