/**
 * Problem: Q0.321 - Valid Anagram
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java. util. Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      String s=sc.next() ;
      String t=sc.next() ;
      if (s.length()!=t.length()) 
      {
        System. out. println ("false");
      } else{
        char[]a=
          s. toCharArray() ;
        char[] b=
          t. toCharArray() ;
        Arrays. sort(a);
        Arrays. sort(b);
        if (Arrays.equals(a, b))
        {
          System. out. println ("true");
        } else{
          System. out. println ("false");
        }
      }
      sc. close() ;
        // Write your solution here
    }
}
