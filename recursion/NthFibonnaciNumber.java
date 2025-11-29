import java.util.Scanner;

class Fibo {
    static int Number(int n){
        if(n==0 || n ==1){
            return n;
        }
        int prev = Number(n-1);
        int prevPrev = Number(n-2);

        int ans = prev + prevPrev;
        return ans;
    } 
}

public class NthFibonnaciNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.close();

        System.out.println(Fibo.Number(n));
    }
}
