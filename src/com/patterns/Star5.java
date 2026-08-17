package com.patterns;

public class Star5 {

    static void main() {

        for (int i=0;i<=5;i++){
            for (int j=1;j<=i*2-1;j++){
                System.out.print(" *");
            }
            System.out.println();
        }
    }


}
