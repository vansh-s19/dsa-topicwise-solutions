import java.util.Scanner;

class SameSign{
    static int Answer1(int n){
        if(n==0){
            return 0;
        }
        // Answer1(n-1);
        // System.out.println(n);

        return Answer1(n-1)+ n;
    }
}

class AlternateSignLogic{
    static int Answer2(int n){
        if(n==0){
            return 0;
        }
        if(n%2==0){
            return Answer2(n-1) - n;
        } else {
            return Answer2(n-1) + n;
        }
    }
}

public class AlternateSign {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.close();
        
        System.out.println(SameSign.Answer1(n));
        System.out.println(AlternateSignLogic.Answer2(n));
        
    }
}
