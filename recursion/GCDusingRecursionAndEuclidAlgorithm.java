import java.util.Scanner;

class GCD{
    static int EuclidAlgo(int x, int y){
        if(y == 0){
            return x;
        }
        return EuclidAlgo(y, x % y);
    }
}

public class GCDusingRecursionAndEuclidAlgorithm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();
        sc.close();

        System.out.println(GCD.EuclidAlgo(x, y));
       
    } 
}
