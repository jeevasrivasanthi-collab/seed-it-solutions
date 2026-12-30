/**
 * Problem: Q0.323 - Top K Frequent Elements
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
        int n=sc.nextInt();
        int []a=new int[n];
        int[]count=new int[n];
        int[]visit=new int[n];
        for(int i=0;i<n;i++){
          a[i]=sc.nextInt();
        }
       int k=sc.nextInt();
      for(int i=0;i<n;i++){
        if(visit[i]==1)
          continue;
        count[i]=1;
        for(int j=0;j<n;j++){
          if(a[i]==a[j]){
            count[i]++;
            visit[j]=1;
          }
        }
      }
      for(int i=0;i<k;i++){
        int max=-1;
        int index=-1;
        for(int j=0;j<n;j++){
          if(visit[j]!=2&&count[j]>max){
            max=count[j];
            index=j;
          }
        }
        System.out.print(a[index]+" ");
        visit[index]=2;
      
      }
      
        // Write your solution here
    }
}
