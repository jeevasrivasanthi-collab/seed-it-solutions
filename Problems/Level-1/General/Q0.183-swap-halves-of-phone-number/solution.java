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
      String n=sc.nextLine();
      int start=n.length()==12?2:0;
      String s=n.substring(start);
      int mid=s.length()/2;
      System.out.print(s.substring(mid)+s.substring(0, mid));
    }
}
