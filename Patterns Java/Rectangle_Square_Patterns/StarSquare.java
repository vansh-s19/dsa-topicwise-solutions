import java.util.Scanner;

public class StarSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int square = sc.nextInt();
        sc.close();

        for(int i=1;i<=square;i++){
            for(int j=1;j<=square;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
