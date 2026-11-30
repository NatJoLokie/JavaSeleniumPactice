package com.java.concepts.sort;

public class BubbleSort {
    static void main() {

        int[] numbers = {7, 2, 9, 4, 1};

        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers.length - 1; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;

                    System.out.println(numbers[j]);
                }
            }
        }

    }

}
