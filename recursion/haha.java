import java.util.Scanner;

public class haha {
    static int countEvenOdd(int num1, int num2, int num3, int num4, int num5, String str) {
        int even_count = 0;
        int odd_count = 0;
        int[] arr = { num1, num2, num3, num4, num5 };
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                even_count++;
            }

            else {
                odd_count++;

            }
        }
            if (str.equals("even")) {
                return even_count;
            } else
                return odd_count;
        }

    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();
        int num4 = sc.nextInt();
        int num5 = sc.nextInt();

        sc.nextLine();
        String str = sc.nextLine();
        sc.close();

        System.out.println(countEvenOdd(num1, num2, num3, num4, num5, str));
    }
}
