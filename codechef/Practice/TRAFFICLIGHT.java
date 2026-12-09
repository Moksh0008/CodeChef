// Problem: TRAFFICLIGHT
// Platform: codechef
// Language: Java​
// Verdict: Accepted
// URL: https://www.codechef.com/START268D/problems/TRAFFICLIGHT
// Solved on: 2026-12-09T15:15:14.239Z


import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);

        int G = sc.nextInt();
        int R = sc.nextInt();
        int T = sc.nextInt();

        int time = T % (G + R);

        if (time < G)
        {
            System.out.println("GREEN");
        }
        else
        {
            System.out.println("RED");
        }
    }
}
