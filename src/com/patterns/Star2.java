package com.patterns;

public class Star2 {

    public void Star2(int n){

        for (int i=0;i<n;i++){
             for (int j=(i+1);j<n;j++){
                 System.out.print(" *");
             }
            System.out.println();

        }
    }

    static void main() {

        Star2 sr1 = new Star2();
        sr1.Star2(5);
    }


}
