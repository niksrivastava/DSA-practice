package com.nikhil.DsaPatterns.TwoPointers;

public class CheckIfTwoStringArraysAreEquivalent {
    public static void main(String[] args) {
        String[] arr1 = {"ac", "b"};
        String[] arr2 = {"a", "bc"};

        boolean ans = equivalent(arr1, arr2);
        System.out.println(ans);
    }

    public static boolean equivalent(String[] arr1, String[] arr2){
        String s1 = "";
        String s2 = "";
        for (int i = 0; i < arr1.length; i++) {
            s1 = s1 + arr1[i];
        }

        for (int i = 0; i < arr2.length; i++) {
            s2 = s2 + arr2[i];
        }

        if(s1.equals(s2)){
            return true;
        }

        return false;
    }
}
