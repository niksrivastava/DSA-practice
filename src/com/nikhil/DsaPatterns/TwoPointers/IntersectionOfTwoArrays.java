package com.nikhil.DsaPatterns.TwoPointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class IntersectionOfTwoArrays {
    public static void main(String[] args) {
        int[] arr1 = {4,9,5};
        int[] arr2 = {9,4,9,8,4};
        int[] ans = intersection(arr1, arr2);
        System.out.println(Arrays.toString(ans));
    }

    public static int[] intersection(int[] arr1, int[] arr2){
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();

        for (int i = 0; i < arr1.length; i++) {
            set1.add(arr1[i]);
        }


        for (int i = 0; i < arr2.length; i++) {
            set2.add(arr2[i]);
        }

        Integer[] nums = set1.toArray(new Integer[0]);

        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            if(set2.contains(nums[i])){
                list.add(nums[i]);
            }
        }

        int[] arr3 = new int[list.size()];

        for (int i = 0; i < list.size(); i++) {
            arr3[i] = list.get(i);
        }

        return arr3;
    }
}
