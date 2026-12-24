/**
 * Problem: Q0.268 - Swap First and Last Words in Sentence
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-24
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         String s=sc.nextLine();
         String[] arr=s.split(" ");
        String temp=arr[0];
          arr[0]=arr[arr.length-1];
          arr[arr.length-1]=temp;
        System.out.println(String.join(" ",arr));
        // Write your solution here
    }
}
