/**
 * Problem: Q0.321 - Valid Anagram
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.next();
        String t=sc.next();
        int[] a=new int[26];
      if(s.length()==t.length()){
        for(int i=0;i<s.length();i++){
          a[s.charAt(i)-'a']++;
          a[t.charAt(i)-'a']--;
        }
        boolean flag=true;
        for(int i=0;i<26;i++){
          if(a[i]!=0){
            flag=false;
            break;
          }
        }
        if(flag==true){
          System.out.println("true");
          }
        else{
          System.out.println("false");
        }
      }
      else{
        System.out.println("false");
      }
        // Write your solution here
    }
}
