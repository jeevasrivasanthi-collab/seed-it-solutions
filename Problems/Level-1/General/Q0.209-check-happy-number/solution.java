/**
 * Problem: Q0.209 - Check Happy Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2027-01-02
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      long n=sc.nextLong();
      boolean found=false;
      for(long i=0;i*(i+1)<=n;i++){
        if(i*(i+1)==n){
          found=true;
          break;
        }
      }
      if(found){
        System.out.print("YES");
   }
      else
      {
        System.out.print("NO");
      }
        // Write your solution here
    }
}
