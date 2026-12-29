/**
 * Problem: Q0.233 - Count Elements Greater Than All Prior Elements
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-29
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      int n=sc.nextInt() ;
      int[]arr =new int [n];
      for(int i=0;i<n;i++){
        arr[i]=sc.nextInt() ;
        
      }
      int max =arr[0];
      int count=1;
      for (int i=1;i<n;i++){
        if (arr[i]>max) {
          count++;
          max=arr[i];
        }
      }
      System. out. println(count);
        // Write your solution here
    }
}
