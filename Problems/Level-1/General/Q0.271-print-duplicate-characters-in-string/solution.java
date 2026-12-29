/**
 * Problem: Q0.271 - Print Duplicate Characters in String
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-29
 * Language: java
 */

import java.util.Scanner;

class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str=sc.nextLine().toLowerCase();
      for (int i=0;i<str.length() ;i++){
        char ch=str.charAt(i);
        if(ch!=' '&& str. indexOf(ch)==i
           && str. indexOf(ch)!=str.lastIndexOf(ch)) {
        
          System. out. print(ch+" ");
          }
      }
        // Write your solution here
    }
}
