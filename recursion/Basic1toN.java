//WAP to print 1 to N natural numbers

import java.util.Scanner;

class RecursionPractiseQ1 {
    static void PrintIncreasing(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        PrintIncreasing(n-1);
        System.out.println(n);
    }
}

public class Basic1toN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();

        RecursionPractiseQ1.PrintIncreasing(n);
    }
}
