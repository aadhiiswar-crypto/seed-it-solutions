/**
 * Problem: Q0.228 - Second Largest Element in Array
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2027-01-01
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int n=sc.nextInt() ;
      int[] a=new int[n];
      for (int i=0;i<n;i++){
        a[i]=sc.nextInt () ;
      }
      int largest=Integer.MIN_VALUE;
      int second =Integer.MIN_VALUE;
      for (int i=0;i<n;i++){
        if(a[i]>largest){
          second=largest;
          largest=a[i];
        }
        else if (a[i]>second &&a[i]!=largest){
          second=a[i];
        }
      }
      System. out. println(second);
      sc. close() ;
        // Write your solution here
    }
}
