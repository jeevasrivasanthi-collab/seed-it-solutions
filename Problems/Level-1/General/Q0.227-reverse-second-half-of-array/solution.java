/**
 * Problem: Q0.227 - Reverse Second Half of Array
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-31
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
         int arr[]=new int[n];
        for(int i=0;i<n;i++){
          arr[i]=sc.nextInt();
    }
      for(int i=n/2,j=n-1;i<j;i++,j--){
      int temp=arr[i];
  arr[i]=arr[j];
  arr[j]=temp;
}
for(int i=0;i<n;i++)
  {
    System.out.print(arr[i]+" ");
  }
}
  }
      
        // Write your solution here
