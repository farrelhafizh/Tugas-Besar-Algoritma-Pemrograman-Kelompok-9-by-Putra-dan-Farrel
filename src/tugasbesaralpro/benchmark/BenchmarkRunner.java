package tugasbesaralpro.benchmark;
import tugasbesaralpro.data.DataGenerator;
import tugasbesaralpro.model.BenchmarkResult;
import tugasbesaralpro.model.SearchResult;
import tugasbesaralpro.model.SortResult;
import tugasbesaralpro.searching.FibonacciSearch;
import tugasbesaralpro.searching.LinearSearch;
import tugasbesaralpro.sorting.BubbleSort;
import tugasbesaralpro.sorting.MergeSort;
import tugasbesaralpro.util.ArrayUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class BenchmarkRunner {

    public static final int DEFAULT_REPEAT_COUNT = 5;
    public static final int[] DEFAULT_SIZES = {100, 1_000, 5_000, 10_000};
    public static final int TARGET_NOT_FOUND = DataGenerator.NILAI_MAX + 1; // 10001

    private final int repeatCount;
    private final int[] sizes;
    private final MergeSort mergeSort = new MergeSort();
    private final BubbleSort bubbleSort = new BubbleSort();
    private final FibonacciSearch fibonacciSearch = new FibonacciSearch();
    private final LinearSearch linearSearch = new LinearSearch();

    public BenchmarkRunner() {
        this(DEFAULT_REPEAT_COUNT, DEFAULT_SIZES);
    }

    public BenchmarkRunner(int repeatCount, int[] sizes) {
        this.repeatCount = Math.max(1, repeatCount);
        this.sizes = sizes.clone();
    }

    public void runAll(int[] baseData, CsvExporter exporter, String outputDir) {
        List<BenchmarkResult> sortingResults = runSortingBenchmarks(baseData);
        List<BenchmarkResult> searchingResults = runSearchingBenchmarks(baseData);

        if (exporter != null) {
            exporter.exportSorting(sortingResults, outputDir + "/benchmark_sorting.csv");
            exporter.exportSearching(searchingResults, outputDir + "/benchmark_searching.csv");
            exporter.exportAll(sortingResults, searchingResults, outputDir + "/benchmark_all.csv");
        }
    }

    public List<BenchmarkResult> runSortingBenchmarks(int[] baseData) {
        List<BenchmarkResult> results = new ArrayList<>();
        String[] conditions = {"Random", "Ascending", "Descending"};
        String[] algorithms = {"Merge Sort", "Bubble Sort"};

        System.out.println("=== BENCHMARK SORTING (24 SKENARIO, AVG " + repeatCount + " RUNS) ===");
        System.out.printf("%-12s | %-6s | %-10s | %-12s | %-10s | %-5s%n",
                "Algoritma", "Ukuran", "Kondisi", "Avg (ns)", "Avg Comp", "Valid");

        for (int n : sizes) {
            int[] slice = ArrayUtils.copyPrefix(baseData, n);
            int[] asc = slice.clone();
            Arrays.sort(asc);
            int[] desc = ArrayUtils.reverseCopy(asc);

            for (String condition : conditions) {
                int[] source = switch (condition) {
                    case "Ascending" -> asc;
                    case "Descending" -> desc;
                    default -> slice;
                };

                for (String algo : algorithms) {
                    BenchmarkResult res = benchmarkSort(algo, n, condition, source);
                    results.add(res);
                    System.out.printf(Locale.US, "%-12s | %-6d | %-10s | %-12.1f | %-10.1f | %-5s%n",
                            algo, n, condition, res.getAvgTimeNs(), res.getAvgComparisons(),
                            res.isValid() ? "PASS" : "FAIL");
                }
            }
        }
        System.out.println();
        return results;
    }

    private BenchmarkResult benchmarkSort(String algo, int n, String condition, int[] source) {
        long totalNs = 0L;
        long totalComp = 0L;
        long minNs = Long.MAX_VALUE;
        long maxNs = Long.MIN_VALUE;
        boolean valid = true;

        for (int r = 0; r < repeatCount; r++) {
            int[] work = ArrayUtils.cloneArray(source);
            long start = System.nanoTime();
            SortResult sr = "Merge Sort".equals(algo)
                    ? mergeSort.sort(work)
                    : bubbleSort.sort(work);
            long elapsed = System.nanoTime() - start;

            totalNs += elapsed;
            totalComp += sr.getComparisons();
            if (elapsed < minNs) minNs = elapsed;
            if (elapsed > maxNs) maxNs = elapsed;
            if (!ArrayUtils.isSortedAscending(work)) valid = false;
        }

        double avgNs = (double) totalNs / repeatCount;
        return new BenchmarkResult(
                "Sorting", algo, n, condition, repeatCount,
                avgNs, avgNs / 1_000_000.0, minNs, maxNs,
                (double) totalComp / repeatCount, valid
        );
    }

    public List<BenchmarkResult> runSearchingBenchmarks(int[] baseData) {
        List<BenchmarkResult> results = new ArrayList<>();
        String[] algorithms = {"Fibonacci Search", "Linear Search"};

        System.out.println("=== BENCHMARK SEARCHING (32 SKENARIO, AVG " + repeatCount + " RUNS) ===");
        System.out.printf("%-18s | %-6s | %-20s | %-12s | %-10s | %-5s%n",
                "Algoritma", "Ukuran", "Skenario", "Avg (ns)", "Avg Comp", "Valid");

        for (int n : sizes) {
            int[] sorted = ArrayUtils.copyPrefix(baseData, n);
            Arrays.sort(sorted);

            int[] targets = {sorted[0], sorted[n / 2], sorted[n - 1], TARGET_NOT_FOUND};
            String[] scenarios = {"Target Awal", "Target Tengah", "Target Akhir", "Target Tidak Ada"};

            for (int i = 0; i < targets.length; i++) {
                int target = targets[i];
                String scenario = scenarios[i];
                boolean expectFound = i < 3;

                for (String algo : algorithms) {
                    BenchmarkResult res = benchmarkSearch(algo, n, scenario, sorted, target, expectFound);
                    results.add(res);
                    System.out.printf(Locale.US, "%-18s | %-6d | %-20s | %-12.1f | %-10.1f | %-5s%n",
                            algo, n, scenario, res.getAvgTimeNs(), res.getAvgComparisons(),
                            res.isValid() ? "PASS" : "FAIL");
                }
            }
        }
        System.out.println();
        return results;
    }

    private BenchmarkResult benchmarkSearch(
            String algo, int n, String scenario, int[] sorted, int target, boolean expectFound
    ) {
        long totalNs = 0L;
        long totalComp = 0L;
        long minNs = Long.MAX_VALUE;
        long maxNs = Long.MIN_VALUE;
        boolean valid = true;

        for (int r = 0; r < repeatCount; r++) {
            long start = System.nanoTime();
            SearchResult sr = "Fibonacci Search".equals(algo)
                    ? fibonacciSearch.search(sorted, target)
                    : linearSearch.search(sorted, target);
            long elapsed = System.nanoTime() - start;

            totalNs += elapsed;
            totalComp += sr.getComparisons();
            if (elapsed < minNs) minNs = elapsed;
            if (elapsed > maxNs) maxNs = elapsed;

            int idx = sr.getIndex();
            boolean ok = expectFound
                    ? (idx >= 0 && idx < sorted.length && sorted[idx] == target)
                    : (idx == -1);
            if (!ok) valid = false;
        }

        double avgNs = (double) totalNs / repeatCount;
        return new BenchmarkResult(
                "Searching", algo, n, scenario, repeatCount,
                avgNs, avgNs / 1_000_000.0, minNs, maxNs,
                (double) totalComp / repeatCount, valid
        );
    }
}