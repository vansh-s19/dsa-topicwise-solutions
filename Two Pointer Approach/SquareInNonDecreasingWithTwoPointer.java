import java.util.*;

class SortSquares {
    static int[] result(int[] arr) {
        int n = arr.length;
        int left = 0;
        int right = n - 1;

        int[] ans = new int[n];
        int k = n - 1; // fill from the end

        while (left <= right) {
            if (Math.abs(arr[left]) > Math.abs(arr[right])) {
                ans[k--] = arr[left] * arr[left];
                left++;
            } else {
                ans[k--] = arr[right] * arr[right];
                right--;
            }
        }
        return ans;
    }
}

public class SquareInNonDecreasingWithTwoPointer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();

        int[] sortedSquares = SortSquares.result(arr);

        for (int x : sortedSquares) {
            System.out.print(x + " ");
        }
    }
}
