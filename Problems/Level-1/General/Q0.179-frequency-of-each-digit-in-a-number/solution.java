/**
 * Problem: Q0.179 - Frequency of Each Digit in a Number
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
      
      String n=sc.next();
      int arr[]=new int[10];
      int i=0;
      while(i<n.length())
      {
        int digit=n.charAt(i)-'0';
        arr[digit]++;
        i++;
      }
    i=0;
      while(i<10)
        {
            System.out.println(i+ " : "+arr[i]);
          i++;
            
          }
        }
        // Write your solution here
    }
