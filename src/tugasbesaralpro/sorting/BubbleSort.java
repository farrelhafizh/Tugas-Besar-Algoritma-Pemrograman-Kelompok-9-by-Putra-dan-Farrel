package tugasbesaralpro.sorting;
import tugasbesaralpro.model.SortResult;
import tugasbesaralpro.util.ArrayUtils;
public class BubbleSort {

    public SortResult sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return new SortResult(0L, 0L, 0L, true);
        }

        long comparisons = 0L;
        long swaps = 0L;
        int n = arr.length;

        long start = System.nanoTime();
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                comparisons++;
                if (arr[j] > arr[j + 1]) {
                    int tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        long elapsed = System.nanoTime() - start;

        return new SortResult(comparisons, swaps, elapsed, ArrayUtils.isSortedAscending(arr));
    }
}