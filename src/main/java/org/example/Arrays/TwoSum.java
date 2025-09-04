package org.example.Arrays;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static void main(String[] args) {
        int[]nums = {2,7,11,15};
        int target =9;
        int[] result = twoSum(nums,target);
        if (result.length == 2) {
            System.out.println("İndekslər: " + result[0] + ", " + result[1]);
        } else {
            System.out.println("Uyğun ədədlər tapılmadı.");
        }
    }
    public static int[]twoSum(int[]num,int target){
        Map<Integer,Integer>map =  new HashMap<>();
        for(int i =0;i<num.length;i++){
            int complement =  target - num[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement),i};
            }
            map.put(num[i],i);
        }
        return new int[]{};

    }
}
