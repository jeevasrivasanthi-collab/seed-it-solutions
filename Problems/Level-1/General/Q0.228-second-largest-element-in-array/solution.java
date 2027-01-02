/**
 * Problem: Q0.228 - Second Largest Element in Array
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
        int arr[]= new int[n];
      for(int i=0;i<n;i++)
        {
          arr[i]=sc.nextInt();
        }
        int max=Integer.MIN_VALUE;
       int second=Integer.MIN_VALUE;
      for(int i=0;i<n;i++)
        {
        if(arr[i]>max)
        {
          second=max;
          max=arr[i];
        }
    else if(arr[i]>second&&arr[i]!=max)
    {
          second=arr[i];
    }
        }
          System.out.println(second);
        }
        // Write your solution here
    }
