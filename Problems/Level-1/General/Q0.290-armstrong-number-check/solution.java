/**
 * Problem: Q0.290 - Armstrong Number Check
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2027-01-02
 * Language: java
 */

import java.util.Scanner;

public class Main {
  public static int power(int base,int powercount)
  {
    int ans=1;
    for(int i=1;i<=powercount;i++)
      {
        ans=ans*base;
      }
      return ans;
  }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      int n=sc.nextInt();
      int temp=n;
      int powercount=0;
      while(n>0)
        {
          powercount++;
          n=n/10;
        }
      int sum=0;
      n=temp;
      while(n>0)
        {
          sum=sum+(power((n%10),powercount));
          n=n/10;
        }
      if(temp==sum)
        System.out.print("Yes");
      else
        System.out.print("No");
          
        // Write your solution here
    }
}
