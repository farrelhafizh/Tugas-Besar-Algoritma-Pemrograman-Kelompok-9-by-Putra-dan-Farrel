package tugasbesaralpro.model;
public class SearchResult {

    private final int index;
    private final long comparisons;
    private final long elapsedNanos;

    public SearchResult(int index, long comparisons, long elapsedNanos) {
        this.index = index;
        this.comparisons = comparisons;
        this.elapsedNanos = elapsedNanos;
    }

    public int getIndex() {
        return index;
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getElapsedNanos() {
        return elapsedNanos;
    }

    public boolean isFound() {
        return index >= 0;
    }
}