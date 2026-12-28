/**
 * Problem: Q0.278 - Reverse Odd Length Words in Sentence
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-28
 * Language: java
 */

import java.util.Scanner;

class solution{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         String str=sc.nextLine() ;
         String []words=str.split(" ");
      for (int i=0;i<words.length;i++){
        if (words[i].length() %2!=0) {
          words[i]=new StringBuilder (words[i]). reverse(). toString() ;
        }
      }
      System. out. println (String.join(" ",words));
        // Write your solution here
    }
}
