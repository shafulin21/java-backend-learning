package Array;

import java.util.Arrays;

public class SortTest {
    public static void main(String[] args) {
        int[] arr = {10, 45, 62, 7894, 31, -46, -864};
        quickSort(arr,0,arr.length-1);
        IO.println(Arrays.toString(arr));
    }

    public static void quickSort(int arr[], int start, int end) {
        if (start >= end) {
            return;
        }
        int base = arr[start];
        int left = start;
        int right = end;
        while (left < right) {
            // 从右向左找，比base 大，right --
            while (left < right && arr[right] >= base) {
                right--;
            }
            // 从左向右找，left ++
            arr[left] = arr[right];
            while (left < right && arr[left] <= base) {
                left++;
            }
            // 比base 大
            arr[right] = arr[left];
        }
        arr[left] = base;
        quickSort(arr, start, left - 1);
        quickSort(arr, left + 1, end);
    }
}
