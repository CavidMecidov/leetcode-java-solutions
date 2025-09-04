package org.example.Arrays;

public class SumEvenNumbers {
    public static void main(String[] args) {
        int[]numbers ={1,2,3,4,5,6};
        int sumCouple = 0;//2+4
        for(int i:numbers){
            if(i%2==0){
                sumCouple+=i;
            }

            }
        System.out.println("Cut ededlerin cemi:" +sumCouple);
        }
    }

