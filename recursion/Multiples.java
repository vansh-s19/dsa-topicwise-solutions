import java.util.Scanner;

class PrintMultiples{
    static void answer(int n, int k){
        if(k==1){
            System.out.println(n);
            return;
        }
        answer(n,k-1);
        System.out.println(n*k);
    }
}

public class Multiples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();
        sc.close();

        PrintMultiples.answer(n, k);
    }
}
