package com.amar.spring.util;

import java.util.ArrayList;

public class TwoPointer {
    public static Integer[] stortedSum(Integer[] nums, int target){
        Integer[] result = new Integer[2];
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i] +nums[j]==target){
                    result[0] = nums[i];
                    result[1] =nums[j];
                }
            }
        }
        return result;
    }
}
