//WAP to print all natural numbers from n to 1 using recursion.

import java.util.Scanner;

class RecursionPractiseQ2 {
    static void PrintDecreasing(int n){
    if(n==1){
        System.out.println(n);
        return;
    }
    System.out.println(n);
    PrintDecreasing(n-1);
}
}

public class nto1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();

        RecursionPractiseQ2.PrintDecreasing(n);

    }
}