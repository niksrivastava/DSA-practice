package com.nikhil.DsaPatterns.TwoPointers;

import java.util.Arrays;

public class MaximumMatchingOfPlayersWithTrainers {
    public static void main(String[] args) {
        int[] players = {4,7,9};
        int[] trainers = {8,2,5,8};
        int ans = matchPlayersAndTrainers(players, trainers);
        System.out.println(ans);
    }

    public static int matchPlayersAndTrainers(int[] players, int[] trainers) {
        Arrays.sort(players);
        Arrays.sort(trainers);

        int i = 0;
        int j = 0;
        int satisfied = 0;

        while(i < players.length && j < trainers.length){
            if(players[i] <= trainers[j]){
                satisfied += 1;
                i++;
                j++;
            }
            else{
                j++;
            }
        }
        return satisfied;
    }
}
