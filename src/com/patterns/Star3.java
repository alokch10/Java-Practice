package com.patterns;

public class Star3 {

    public void Star3(int n){

        for (int i=0;i<n;i++){
            for (int j=0;j<i;j++){
                System.out.print(" *");
            }
            System.out.println();
        }

    }

    static void main() {
        Star3 s3 = new Star3();
        s3.Star3(5);
    }


}
