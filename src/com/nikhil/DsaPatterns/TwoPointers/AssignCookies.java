package com.nikhil.DsaPatterns.TwoPointers;
import java.util.*;

public class AssignCookies {
    public static void main(String[] args) {
        int[] g = {1,2,3};
        int[] s = {1,1};
        int ans = findContentChildren(g, s);
        System.out.println(ans);
    }

    public static int findContentChildren(int[] g, int[] s){
        Arrays.sort(g);
        Arrays.sort(s);

        int i = 0;
        int j = 0;
        int contentChildren = 0;

        while(i < g.length && j < s.length){
            if(g[i] <= s[j]){
                contentChildren += 1;
                i++;
                j++;
            }
            else{
                j++;
            }
        }
        return contentChildren;
    }
}
