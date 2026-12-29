/**
 * Problem: Q0.174 - Find Maximum Digit in a Number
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
        String str=sc.nextLine();
        int strlen=str.length();
      char max='0';
      for(int i=0;i<strlen;i++)
        {
          if(str.charAt(i)>max)
            max=str.charAt(i);
        }
    
  System.out.println(max);
        // Write your solution here
    }
}
