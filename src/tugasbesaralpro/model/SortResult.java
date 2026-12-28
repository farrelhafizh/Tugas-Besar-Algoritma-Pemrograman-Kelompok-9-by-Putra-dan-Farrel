package tugasbesaralpro.model;
public class SortResult {

    private final long comparisons;
    private final long swapsOrShifts;
    private final long elapsedNanos;
    private final boolean sortedAscending;

    public SortResult(long comparisons, long swapsOrShifts, long elapsedNanos, boolean sortedAscending) {
        this.comparisons = comparisons;
        this.swapsOrShifts = swapsOrShifts;
        this.elapsedNanos = elapsedNanos;
        this.sortedAscending = sortedAscending;
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getSwapsOrShifts() {
        return swapsOrShifts;
    }

    public long getElapsedNanos() {
        return elapsedNanos;
    }

    public boolean isSortedAscending() {
        return sortedAscending;
    }
}