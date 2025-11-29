import java.util.Scanner;

class Properties{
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

    static void sortArrayByParity(int[] arr){
        int n = arr.length;
        int left = 0;
        int right = n - 1;

        while(left < right){
            if(arr[left] % 2 != 0 && arr[right]%2 == 0){
                swap(arr, left, right);
                left++;
                right--;
            }
            if(arr[left] % 2 == 0){
                left++;
            }
            if(arr[right] % 2 == 1){
                right--;
            }
        }

    }
}

public class EvenInBeginningThenOdd {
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
        Properties.PrintArray(arr);

        
        System.out.print("SortedByParityArray: ");
        Properties.sortArrayByParity(arr);
        Properties.PrintArray(arr);
    }
}
