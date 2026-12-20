package com.arryas;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {

		int[] arr = { 2, 5, 3, 6, 3, 5, 1, 8, 10, 9 };

		System.out.println("Before Sorting");
		System.out.println(Arrays.toString(arr));
		int temp = 0;

		for (int i = 0; i < arr.length - 1; i++) {

			for (int j = 0; j < arr.length-1-i; j++) {
				if (arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}

			}

		}
		
		System.out.println(Arrays.toString(arr));

	}

}
