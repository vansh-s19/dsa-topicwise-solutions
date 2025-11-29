

class Array{
    static void print(int[] arr, int idx){
        if(idx == arr.length){
            return;
        }
        System.out.println(arr[idx]);
        print(arr, idx+1);

    }
}

public class PrintAllValuesOfArray {
    public static void main(String[] args) {
        

        int[] arr = {5,6,7,8,9};
        Array.print(arr, 0);
    }
}
