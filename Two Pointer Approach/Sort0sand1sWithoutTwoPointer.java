import java.util.Scanner;

class ArraysUtilities{
    static void PrintArray(int[] arr){
        for(int i=0; i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }


    static void SortZerosAndOnes(int[] arr){
        int n = arr.length;
        int zeroes = 0;
        for(int i=0; i<n;i++){
            if(arr[i]==0) {
                zeroes++;
            }
        }
        for(int i=0;i<n;i++){
            if(i < zeroes){
                arr[i] = 0;
            } else {
                arr[i] = 1;
            }
        }
    }
}

public class Sort0sand1sWithoutTwoPointer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of elements: ");
        int n = sc.nextInt();
        
        System.out.println("enter the elements (0s and 1s");
        int[] arr = new int[n];
        for(int i=0; i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        sc.close();

        System.out.print("Array you selected: ");
        ArraysUtilities.PrintArray(arr);

        System.out.print("Sorted Array: ");
        ArraysUtilities.SortZerosAndOnes(arr);
        ArraysUtilities.PrintArray(arr);


    }
}
