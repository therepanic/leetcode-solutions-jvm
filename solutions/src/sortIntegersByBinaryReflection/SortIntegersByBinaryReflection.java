package sortIntegersByBinaryReflection;

import java.util.function.IntBinaryOperator;

public class SortIntegersByBinaryReflection {
    public int[] sortByReflection(int[] nums) {
        quickSort(nums, 0, nums.length - 1, (a, b) -> {
            int ra = Integer.reverse(a) >>> Integer.numberOfLeadingZeros(a);
            int rb = Integer.reverse(b) >>> Integer.numberOfLeadingZeros(b);
            int cmp = Integer.compare(ra, rb);
            return cmp != 0 ? cmp : Integer.compare(a, b);
        });
        return nums;
    }

    public static void quickSort(int[] arr, int low, int high, IntBinaryOperator comp) {
        if (low >= high) return;

        int pivot = arr[low + (high - low) / 2];
        int i = low, j = high;

        while (i <= j) {
            while (comp.applyAsInt(arr[i], pivot) < 0) i++;
            while (comp.applyAsInt(arr[j], pivot) > 0) j--;
            if (i <= j) {
                int tmp = arr[i];
                arr[i++] = arr[j];
                arr[j--] = tmp;
            }
        }

        quickSort(arr, low, j, comp);
        quickSort(arr, i, high, comp);
    }
}
