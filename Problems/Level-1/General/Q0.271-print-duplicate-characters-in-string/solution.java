/**
 * Problem: Q0.271 - Print Duplicate Characters in String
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
         String s=sc.nextLine().toLowerCase();
         for(int i=0;i<s.length();i++){
           int count=0;
           for(int j=0;j<s.length();j++)
             {
               if(s.charAt(i)==s.charAt(j)){
                 count++;
               }
             }
           if(s.charAt(i)!=' '&&count>1&&s.indexOf(s.charAt(i))==i) {
             System.out.print(s.charAt(i) + " ");
           }
         }
    }
}
