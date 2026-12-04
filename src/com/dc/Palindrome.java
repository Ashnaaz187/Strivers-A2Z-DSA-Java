package com.dc;

public class Palindrome {
	public static void main(String[] args) {

		int a[] = {1, 2, 1};

		int i;

		for (i = 0; i < a.length / 2; i++) {

			if (a[i] != a[a.length - i - 1]) {
				break;
			}
		}


		if (  i == a.length / 2) {
			System.out.println("Palindrome Array");
		} else {
			System.out.println("Not a Palindrome Array");
		}
	}
}
