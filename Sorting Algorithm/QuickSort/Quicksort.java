import java.util.Arrays;

class Sort {
    static void swap(int[] arr, int x, int y) {
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }

    static int partition(int[] arr, int st, int end) {
        int pivot = arr[st];
        int count = 0;
        for (int i = st + 1; i <= end; i++) {
            if (arr[i] <= pivot) {
                count++;
            }
        }
        int pivotIdx = st + count;
        swap(arr, st, pivotIdx);

        int i = st;
        int j = end;
        while (i < pivotIdx && j > pivotIdx) {
            while (i < pivotIdx && arr[i] <= pivot) i++;
            while (j > pivotIdx && arr[j] > pivot) j--;

            if (i < pivotIdx && j > pivotIdx) {
                swap(arr, i, j);
                i++;
                j--;
            }
        }
        return pivotIdx;
    }

    static void quick(int[] arr, int st, int end) {
        if (st >= end) return;

        int pi = partition(arr, st, end);
        quick(arr, st, pi - 1);
        quick(arr, pi + 1, end);
    }
}

public class Quicksort {
    public static void main(String[] args) {
        int[] arr = {10, 7, 8, 9, 1, 5};
        Sort.quick(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr)); // prints sorted array
    }
}
