package com.array;

public class CountEven {

    static void main() {
        int[] num = {1,2,5,3,7,4};
        int count =0;

        for (int i=0;i<num.length;i++){

            int c = num[i];

            if(c%2==0){

                count= count+1;
                System.out.println("even number is :" + c);
            }
        }

        System.out.println("the count of even number is : " + count);
    }
}
