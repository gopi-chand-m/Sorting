package com.arryas;

import java.util.Arrays;

public class SelectionSort {

	public static void main(String[] args) {

		int[] arr = { 2, 5, 3, 6, 3, 5, 1, 8, 10, 9 };

		System.out.println("Before Sorting");
		System.out.println(Arrays.toString(arr));
		int temp = 0;
		for (int i = 0; i < arr.length - 1; i++) {
			int minIndex = i;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[minIndex]) { // if we want to print in Descending Order change the Less than (<) to
												// Greater than (>) in IF Condition;
					minIndex = j;
				}
			}

			temp = arr[i];
			arr[i] = arr[minIndex];
			arr[minIndex] = temp;
		}

		System.out.println("After Sorting");
		System.out.println(Arrays.toString(arr));
	}

}
