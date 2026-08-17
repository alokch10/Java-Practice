package com.array;

public class ArrayNumberFinding {

    static void main() {

        int[] num = {1,5,3,6,8};

        int input = 3;

        for (int i=0;i<num.length;i++){

            if (num[i] == input){
                System.out.println("input preset in "+ (num[i]));
                break;
            }
        }

    }
}
