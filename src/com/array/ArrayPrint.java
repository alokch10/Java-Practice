package com.array;

import java.lang.classfile.attribute.SyntheticAttribute;
import java.util.Scanner;

public class ArrayPrint {
    static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size = sc.nextInt();
        //size get initialized
        int[] num = new int[size];

        for (int i = 0;i<num.length;i++){
            //number will get inserted in i One by one
            num[i]= sc.nextInt();

        }

        //printig process

        System.out.println("your number");
        for (int i= 0;i<num.length;i++){
            System.out.print(" " + num[i]);
        }
    }
}
