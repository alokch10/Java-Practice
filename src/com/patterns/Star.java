package com.patterns;

public class Star {

    static void main() {

       Star sr = new Star();
       sr.patern1(5);

    }

    public void patern1(int n){

        for (int i = 0; i<n;i++){

            for(int j=0;j<n;j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

    }

}
