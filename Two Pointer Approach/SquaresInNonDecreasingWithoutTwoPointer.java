import java.util.Scanner;
import java.util.Arrays;

class Functions1{

    static void PrintArray(int[] arr){
        for(int i=0; i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    static void NonDreasing(int[] arr){
        int n = arr.length;
        int left = 0;
        int right = n-1;

        while(left < right){
            if(arr[left] < arr[right]){
                swap(arr, left, right);
                left++;
                right--;
            }
        }
    }

    static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}

public class SquaresInNonDecreasingWithoutTwoPointer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i =0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }

        for(int i = 0; i < arr.length;i++){
            if(arr[i] < 0){
                arr[i] = arr[i] * -1;
            }
            arr[i] = arr[i]*arr[i];
        }

        sc.close();
        
        //Functions1.NonDreasing(arr);
        Arrays.sort(arr);
        Functions1.PrintArray(arr);
    }
}
