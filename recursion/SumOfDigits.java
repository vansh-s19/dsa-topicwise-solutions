import java.util.Scanner;

class Sum{
    static int Digits(int n){
        if(n>=0 && n<=9){
            return n;
        }
        int smallAns = Digits(n/10);
        int lastDigit = n%10;
        return smallAns + lastDigit;
    }
}

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();

        System.out.println(Sum.Digits(n));
    }
}
