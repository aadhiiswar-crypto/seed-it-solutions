/**
 * Problem: Q0.323 - Top K Frequent Elements
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      int n=sc.nextInt() ;
      int []a=new int [n];
      for (int i=0;i<n;i++){
        a[i]=sc.nextInt() ;
      }
      int k=sc.nextInt() ;
      boolean[] used=new boolean[n];
      for (int i=0;i<k;i++){
        int max=0;
        int ans=-1;
        for (int j=0;j<n;j++){
          if (used[j])
            continue;
          int count=0;
          for (int x=0;x<n;x++){
            if(a[j]==a[x])
                count++;
            }
              if (count>max){
                max=count;
                ans=j;
                  
          }
        }
        if(ans!=-1){
          System.out.print(a[ans]+" ") ;
                    for (int x=0;x<n;x++){
                      if(a[x]==a[ans]){
                   used[x]=true; 
          }     }
        }
      }
      sc. close() ;
        // Write your solution here
    }    }
