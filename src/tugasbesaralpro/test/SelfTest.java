package tugasbesaralpro.test;

import tugasbesaralpro.benchmark.BenchmarkRunner;
import tugasbesaralpro.benchmark.CsvExporter;
import tugasbesaralpro.data.DataGenerator;
import tugasbesaralpro.model.BenchmarkResult;
import tugasbesaralpro.model.SearchResult;
import tugasbesaralpro.model.SortResult;
import tugasbesaralpro.searching.FibonacciSearch;
import tugasbesaralpro.searching.LinearSearch;
import tugasbesaralpro.sorting.BubbleSort;
import tugasbesaralpro.sorting.MergeSort;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class SelfTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void runAll() {
        passed = 0;
        failed = 0;

        System.out.println("=== SELF-TEST TERPADU (ANTREAN PASIEN) ===");
        testDataGenerator();
        testSorting();
        testSearching();
        testCsvExporter();

        System.out.printf("%nHasil: %d PASS, %d FAIL%n", passed, failed);
        if (failed > 0) {
            throw new AssertionError("SelfTest gagal dengan " + failed + " error.");
        }
    }

    private static void testDataGenerator() {
        int[] d1 = DataGenerator.generateDataset();
        int[] d2 = DataGenerator.generateDataset();
        check(d1.length == DataGenerator.JUMLAH_DATA, "Jumlah data 10000");
        check(Arrays.equals(d1, d2), "Reproduksibilitas Seed 42");
        for (int v : d1) {
            if (v < DataGenerator.NILAI_MIN || v > DataGenerator.NILAI_MAX) {
                fail("Nilai di luar rentang 1..10000: " + v);
                return;
            }
        }
        pass("Rentang nomor antrean (1..10000)");
    }

    private static void testSorting() {
        int[] sample = {35, 12, 48, 7, 26, 19, 41};
        int[] expected = {7, 12, 19, 26, 35, 41, 48};

        MergeSort merge = new MergeSort();
        BubbleSort bubble = new BubbleSort();

        int[] a = sample.clone();
        SortResult r1 = merge.sort(a);
        check(Arrays.equals(a, expected) && r1.isSortedAscending(), "MergeSort valid");

        int[] b = sample.clone();
        SortResult r2 = bubble.sort(b);
        check(Arrays.equals(b, expected) && r2.isSortedAscending(), "BubbleSort valid");
    }

    private static void testSearching() {
        int[] sorted = {10, 25, 40, 55, 70, 85, 100, 120};
        FibonacciSearch fib = new FibonacciSearch();
        LinearSearch lin = new LinearSearch();

        for (int target : new int[]{10, 55, 120}) {
            SearchResult r1 = fib.search(sorted, target);
            SearchResult r2 = lin.search(sorted, target);
            check(r1.isFound() && sorted[r1.getIndex()] == target, "FibonacciSearch ketemu " + target);
            check(r2.isFound() && sorted[r2.getIndex()] == target, "LinearSearch ketemu " + target);
        }

        check(fib.search(sorted, 10001).getIndex() == -1, "FibonacciSearch not found");
        check(lin.search(sorted, 10001).getIndex() == -1, "LinearSearch not found");
    }

    private static void testCsvExporter() {
        BenchmarkResult row = new BenchmarkResult(
                "Sorting", "Merge Sort", 100, "Random",
                BenchmarkRunner.DEFAULT_REPEAT_COUNT, 500.0, 0.0005,
                400L, 600L, 120.0, true
        );
        CsvExporter exporter = new CsvExporter();
        try {
            Path tmp = Files.createTempFile("tubes_antrean_", ".csv");
            exporter.exportSorting(List.of(row), tmp.toString());
            String content = Files.readString(tmp);
            Files.deleteIfExists(tmp);
            check(content.contains(CsvExporter.CSV_HEADER) && content.contains("Merge Sort"), "CsvExporter valid");
        } catch (IOException e) {
            fail("CsvExporter error: " + e.getMessage());
        }
    }

    private static void check(boolean ok, String label) {
        if (ok) pass(label);
        else fail(label);
    }

    private static void pass(String label) {
        passed++;
        System.out.println("[PASS] " + label);
    }

    private static void fail(String label) {
        failed++;
        System.out.println("[FAIL] " + label);
    }
}