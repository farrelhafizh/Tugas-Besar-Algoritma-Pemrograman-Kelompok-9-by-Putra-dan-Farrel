package tugasbesaralpro.sorting;
import tugasbesaralpro.model.SortResult;
import tugasbesaralpro.util.ArrayUtils;
public class MergeSort {

    public SortResult sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return new SortResult(0L, 0L, 0L, true);
        }

        long[] comparisons = {0L};
        long[] merges = {0L};
        int[] temp = new int[arr.length];

        long start = System.nanoTime();
        mergeSortRec(arr, temp, 0, arr.length - 1, comparisons, merges);
        long elapsed = System.nanoTime() - start;

        return new SortResult(comparisons[0], merges[0], elapsed, ArrayUtils.isSortedAscending(arr));
    }

    private void mergeSortRec(int[] arr, int[] temp, int left, int right, long[] comparisons, long[] merges) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSortRec(arr, temp, left, mid, comparisons, merges);
        mergeSortRec(arr, temp, mid + 1, right, comparisons, merges);
        merge(arr, temp, left, mid, right, comparisons, merges);
    }

    private void merge(int[] arr, int[] temp, int left, int mid, int right, long[] comparisons, long[] merges) {
        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            comparisons[0]++;
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
                merges[0]++;
            }
        }

        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];

        for (int idx = left; idx <= right; idx++) {
            arr[idx] = temp[idx];
        }
    }
}