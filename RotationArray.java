package com.arryas;

import java.util.Arrays;
import java.util.Scanner;


public class RotationArray {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};
        int k = 2;

        for (int i = 0; i < k; i++) {
            int first = arr[0];

            for (int j = 0; j < arr.length - 1; j++) {
                arr[j] = arr[j + 1];
            }

            arr[arr.length - 1] = first;
        }

        System.out.println("After Left Rotation:");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}