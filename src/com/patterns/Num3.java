package com.patterns;

public class Num3 {

    static void main() {
        int n = 5;

        for (int i = 1;i<n;i++){
            for (int j= i;j<n+1;j++){
                System.out.print(" "+ j);
            }
            System.out.println();
        }
    }
}
