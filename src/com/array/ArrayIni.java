package com.array;

import java.util.Scanner;

public class ArrayIni {

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of arrray");
        int size = sc.nextInt();


       int[] num = new int[size];
        System.out.println("enter the value one by one");

       for (int i=0;i<num.length;i++){

           num[i]= sc.nextInt();

       }

        System.out.println("your number");
       for (int i=0;i<num.length;i++){
           System.out.println(num[i]);
       }

    }
}
