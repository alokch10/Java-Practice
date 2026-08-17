package com.switchcase;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class SwitchPrac {

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the marks");
        int marks = sc.nextInt();
        int index = marks /10;

        switch (index){

            case 10:
            case 9:
            case 8:
                System.out.println("very good");
                break;
            case 7:
                System.out.println("good");
                break;
            case 6:
                System.out.println("need to improve");
                break;
            case 5:
                System.out.println("very bad");
                break;
            default:
                System.out.println("fail");
                break;
        }
    }
}
