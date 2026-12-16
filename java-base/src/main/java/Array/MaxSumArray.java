package Array;

/**
 * ClassName: ArrayTest02
 * Package: PACKAGE_NAME
 * Description:输入一个整形数组，数组里有正数也有负数。数组中连续的一个或多个整数组成一个子数组，每个子数组都有一个和。求所有子数组的和的最大值。要求时间复杂度为O(n)。
 * 例如：输入的数组为1, -2, 3, -10, -4, 7, 2, -5，和最大的子数组为3, 10, -4, 7, 2，因此输出为该子数组的和18。
 *
 * @author ayp
 * @version 1.0
 * @since 2026/12/10 10:41
 */

public class MaxSumArray {
    static void main(String[] args) {
        int[] arr = {1, -2, 3, 10, -4, 7, 2, -5};
        int i = getGratestSum(arr);
        IO.println(i);
    }

    public static int getGratestSum(int[] arr) {
        int maxSum = 0;
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int temp = maxSum;
        for (int i = 0; i < arr.length; i++) {
            temp += arr[i];
            if (temp < 0) {
                temp = 0;
            }
            if (temp > maxSum) {
                maxSum = temp;
            }
        }
        if (maxSum == 0) {
            maxSum = arr[0];
            for (int i = 1; i < arr.length; i++) {
                if (maxSum < arr[i]) {
                    maxSum = arr[i];
                }
            }
        }

        return maxSum;
    }
}
