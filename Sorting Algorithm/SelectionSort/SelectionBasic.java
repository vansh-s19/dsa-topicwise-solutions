import java.util.Scanner;

class sort{
    static void Selection(int[] arr){
        int n = arr.length;

        for(int i=0;i<n-1;i++){
            int min_index=i;
            for(int j=i+1; j<n;j++){
                if(arr[j]<arr[min_index]){
                    min_index= j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min_index];
            arr[min_index] = temp;
        }
    }
}

public class SelectionBasic {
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

        sort.Selection(arr);

        for(int i : arr){
            System.out.print(i + " ");
        }
    }

    
}
