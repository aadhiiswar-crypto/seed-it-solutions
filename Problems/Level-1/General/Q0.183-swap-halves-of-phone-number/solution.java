/**
 * Problem: Q0.183 - Swap Halves of Phone Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-25
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      String n=sc.next() ;
      String phone;
      if (n.length() ==12){
        phone=n.substring(2) ;
      }else{
        phone=n;
      }
      int mid=phone.length() /2;
      String first=phone.substring(0, mid);
      String second=phone.substring(mid);
      System. out. println (second+first);
      sc. close() ;
        // Write your solution here
    }
}
