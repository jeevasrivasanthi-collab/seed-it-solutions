/**
 * Problem: Q0.207 - Check Trimorphic Number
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
      int n=sc.nextInt();
      for(int num=1;num<=n;num++){
        String s=num+"";
        int sum=0;
        for(int i=0;i<s.length();i++){
          int digit=s.charAt(i)-'0';
          int power=1;
          for(int j=1;j<=i+1;j++)
        {
          power=power*digit;
        }
          sum=sum+power;
      }
        if(sum==num){
          System.out.print(num+" ");
        }
      }
        // Write your solution here
    }
}
