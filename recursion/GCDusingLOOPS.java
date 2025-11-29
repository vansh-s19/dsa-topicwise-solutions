import java.util.Scanner;

class Common{
    static void poop(int n, int m){
        int gcd = 1;

        for(int i=Math.min(n,m); i>=1; i--){
        if(n % i == 0 && m % i == 0){
            gcd = i;
            break;
        }
        }
        System.out.println(gcd);
    }  
}

public class GCDusingLOOPS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        sc.close();

        Common.poop(n, m);
    }
}
