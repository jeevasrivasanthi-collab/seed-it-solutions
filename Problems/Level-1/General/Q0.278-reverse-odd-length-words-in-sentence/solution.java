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

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a=sc.nextLine();
        String arr[]=a.split(" ");
        for(int i=0;i<arr.length;i++)
          {
            if(arr[i].length()%2!=0)
            {
              for(int j=arr[i].length()-1;j>=0;j--)
                {
                  System.out.print(arr[i].charAt(j));
                }
            }
            else
            {
              System.out.print(arr[i]);
            }
        if(i<arr.length-1)
          System.out.print(" ");
          }
    }
}
