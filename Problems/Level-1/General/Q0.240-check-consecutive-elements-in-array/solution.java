/**
 * Problem: Q0.240 - Check Consecutive Elements in Array
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2027-01-02
 * Language: java
 */

import java.util.Scanner;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      int n=sc.nextInt();
      int arr[]=new int[n];
     for(int i=0;i<n;i++) {
    
        arr[i]=sc.nextInt();
    }
      Arrays.sort(arr);
      boolean flag=true;
      for(int i=1;i<n;i++){
        
          if(arr[i]!=arr[i-1]+1){
            flag=false;
        break;
        
     }
}
    if(flag==true)
      System.out.println("Yes");
    
        else
        System.out.println("No");
        
      
      
        // Write your solution here
    }
}
