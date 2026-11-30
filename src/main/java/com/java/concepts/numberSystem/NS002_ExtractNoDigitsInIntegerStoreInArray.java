package com.java.concepts.numberSystem;

import java.util.Arrays;

public class NS002_ExtractNoDigitsInIntegerStoreInArray {
    /*
       Extract the numbers from Right to Left and store them in an array
       Example: [7,6,5,4,3,2,1]
     */
    static void main() {

        int inputNo = 1234567891;
        int tempNo = inputNo;
        int inputSize = 0;
        while (tempNo > 0) {
            inputSize++;
            tempNo = tempNo / 10;
        }
        System.out.println(tempNo);
        System.out.println(inputSize);
        int[] arr = new int[inputSize];
        System.out.println(Arrays.toString(arr));
        int ext;
        int i = 0;
        while (inputNo > 0) {
            ext = inputNo % 10;
            System.out.println(ext);
            arr[i] = ext;
            inputNo = inputNo / 10;
//            System.out.println(inputNo);
            i++;
        }
        System.out.println(Arrays.toString(arr));


    }
}
