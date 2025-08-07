package com.evs.java.practice;

import java.net.MulticastSocket;
import java.util.Iterator;

public class AllArrayPrograms {

	public static void main(String args[]) {
//		printSingArr();
		arrayAddition();
//		mergeArray();

	}

	public static void printSingArr() {
		int[] num = { 8, 4, 5, 2, 7, 4 };
		for (int i = 0; i < num.length; i++) {
			System.out.println(num[i]);
		}
	}

	public static void arrayAddition() {
		// we know that array is fixed in size and hold value from 0 . and array allows
		// duplikacy.
		int[] num1 = { 1, 2, 3, 4, 5 };
		// this first array is fixed in size [5]
		int[] num2 = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
		// this second array is fixed in size [10]
		int[] result = new int[10];
		for (int i = 0; i < result.length; i++) {
			if (i < num1.length) {
				result[i] = num1[i] + num2[i];
			} else {
				result[i] = num2[i];
			}
		}

		for (int value : result) {
			System.out.println(value + " ");
		}
	}

	public static void mergeArray() {
		int[] num1 = { 1, 2, 3 };
		int[] num2 = { 4, 5, 6, 7 };
		// create new array and merge them
		int[] merge = new int[num1.length + num2.length];
		// adding first array element in merge.
		for (int i = 0; i < num1.length; i++) {
			merge[i] = num1[i];
		}
		// adding second array in merge
		for (int i = 0; i < num2.length; i++) {
			merge[num1.length + i] = num2[i];
		}

		// now print all merge value
		for (int value : merge) {
			System.out.println(value + " ");
		}
	}

}
