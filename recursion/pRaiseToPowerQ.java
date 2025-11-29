import java.util.Scanner;

class power{
    static int answer(int p, int q){
        if (q==1) return 1;
        int smallAns = answer(p, q-1);
        return smallAns * p;
    }
}

public class pRaiseToPowerQ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();
        int q = sc.nextInt();
        sc.close();

        System.out.println(power.answer(p, q));
    }
}
