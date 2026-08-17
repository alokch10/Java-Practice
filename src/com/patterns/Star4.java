package com.patterns;

public class Star4 {

    static void main() {
        int n = 5;

        for (int i=1;i<=n;i++) {
            for (int j= i+1;j<=n;j++){
                System.out.print(" *");

            }

            System.out.println();

        }
    }
}
