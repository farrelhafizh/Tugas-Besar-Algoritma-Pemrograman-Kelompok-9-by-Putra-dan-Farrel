package tugasbesaralpro.searching;
import tugasbesaralpro.model.SearchResult;
public class FibonacciSearch {

    public SearchResult search(int[] arr, int target) {
        long comparisons = 0L;
        long start = System.nanoTime();

        if (arr == null || arr.length == 0) {
            return new SearchResult(-1, comparisons, System.nanoTime() - start);
        }

        int n = arr.length;
        int fibMMm2 = 0;
        int fibMMm1 = 1;
        int fibM = fibMMm2 + fibMMm1;

        while (fibM < n) {
            fibMMm2 = fibMMm1;
            fibMMm1 = fibM;
            fibM = fibMMm2 + fibMMm1;
        }

        int offset = -1;

        while (fibM > 1) {
            int i = Math.min(offset + fibMMm2, n - 1);

            comparisons++;
            if (arr[i] < target) {
                fibM = fibMMm1;
                fibMMm1 = fibMMm2;
                fibMMm2 = fibM - fibMMm1;
                offset = i;
            } else {
                comparisons++;
                if (arr[i] > target) {
                    fibM = fibMMm2;
                    fibMMm1 = fibMMm1 - fibMMm2;
                    fibMMm2 = fibM - fibMMm1;
                } else {
                    return new SearchResult(i, comparisons, System.nanoTime() - start);
                }
            }
        }

        if (fibMMm1 == 1 && offset + 1 < n) {
            comparisons++;
            if (arr[offset + 1] == target) {
                return new SearchResult(offset + 1, comparisons, System.nanoTime() - start);
            }
        }

        return new SearchResult(-1, comparisons, System.nanoTime() - start);
    }
}