package com.array;

public class ArrayAdd {
    static void main() {

        int[] num = {3,2,1,5};

        int sum =0;

        for (int i=0;i<num.length;i++){

            sum = sum + num[i];
        }
        System.out.println(sum);
    }
}
