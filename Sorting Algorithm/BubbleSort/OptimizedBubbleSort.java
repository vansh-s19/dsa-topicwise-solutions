import java.util.Scanner;

class OpSort{
    static void OptmizedBS(int[] arr){
        int n = arr.length;

        for(int i=0; i<n-1;i++){
            boolean flag = false;
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    flag = true;
                }
            }
            if(flag==false){
                return;
            }
        }
    }
}

public class OptimizedBubbleSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of Elements in Array : ");
        int n = sc.nextInt();

        System.out.println("Enter the Elements in Array: ");
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        sc.close();

        OpSort.OptmizedBS(arr);

        for(int i : arr){
            System.out.print(i + " ");
        }
    }
}
