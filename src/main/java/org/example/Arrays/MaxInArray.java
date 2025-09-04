package org.example.Arrays;

public class MaxInArray {
    public static void main(String[] args) {
        int [] arrays ={1,2,4,5};
        int max =arrays[0];
        for(int i:arrays){
            if(i>max){
                max =i;
            }

        }
        System.out.println("En boyuk eded:"+ max);

    }
}
