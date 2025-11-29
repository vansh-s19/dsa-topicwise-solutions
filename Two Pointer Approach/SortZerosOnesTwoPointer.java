import java.util.Scanner;

class Functions{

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

    static void Sorting(int[] arr){
        int n = arr.length;
        int left = 0; //these are indexes
        int right = n-1; //these are indexes

        while(left < right){
            if(arr[left] == 1 && arr[right] == 0){
                swap(arr, left, right);
                left++;
                right--;
            }
            if(arr[left]==0){
                left++;
            }
            if(arr[right]==1){
                right--; 
            }
        } 
    }

}

public class SortZerosOnesTwoPointer {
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
        Functions.PrintArray(arr);

        System.out.print("Sorted Array: ");
        Functions.Sorting(arr);
        Functions.PrintArray(arr);

    }
}
