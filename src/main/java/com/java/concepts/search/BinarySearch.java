package com.java.concepts.search;

public class BinarySearch {
    static void main() {
//                        0, 1, 2, 3, 4, 5, 6, 7, 8, 9,  10, 11, 12, 13, 14, 15, 16, 17, 18, 19
        int[] inputArr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20};
        int target = 2;
        int result = binarySearch(inputArr, target);
        if (result != -1) {
            System.out.println(result);
        } else {
            System.out.println("Element not found");
        }
    }

    public static int binarySearch(int[] inputArr, int target) {

        int left = 0;
        int right = inputArr.length - 1;
        int mid = 0;

        while (left <= right) {
            mid = (left + right) / 2;
            if (inputArr[mid] == target) {
                return mid;
            } else if (inputArr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}
