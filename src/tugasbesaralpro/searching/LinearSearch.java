package tugasbesaralpro.searching;
import tugasbesaralpro.model.SearchResult;
public class LinearSearch {

    public SearchResult search(int[] arr, int target) {
        long comparisons = 0L;
        long start = System.nanoTime();

        if (arr == null || arr.length == 0) {
            return new SearchResult(-1, comparisons, System.nanoTime() - start);
        }

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                return new SearchResult(i, comparisons, System.nanoTime() - start);
            }
        }

        return new SearchResult(-1, comparisons, System.nanoTime() - start);
    }
}