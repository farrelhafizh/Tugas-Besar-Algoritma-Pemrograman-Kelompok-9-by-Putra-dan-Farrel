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
import tugasbesaralpro.test.SelfTest;
import tugasbesaralpro.util.ArrayUtils;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final int[] MASTER_DATASET = DataGenerator.generateDataset();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = readInt("Pilih menu (0-5): ", 0, 5);

            switch (choice) {
                case 1:
                    handleDatasetInfo();
                    break;
                case 2:
                    handleSortingDemo();
                    break;
                case 3:
                    handleSearchingDemo();
                    break;
                case 4:
                    handleSelfTest();
                    break;
                case 5:
                    handleFullBenchmark();
                    break;
                case 0:
                    running = false;
                    System.out.println("\nTerima kasih telah menggunakan aplikasi Tugas Besar Antrean Pasien.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }

            if (running) {
                System.out.print("\nTekan ENTER untuk kembali ke menu utama...");
                SCANNER.nextLine();
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n===============================================================");
        System.out.println("   TUGAS BESAR ALGORITMA & PEMROGRAMAN - ALPRO E - Kelompok 9  ");
        System.out.println("   Muhammad Aqilah Sardi Syaputra - 202510370110004             ");
        System.out.println("   Mohammad Farrel Hafizh Al Bintang - 202510370110012          ");
        System.out.println("   Studi Kasus: Antrean Pasien (Nomor Antrean)            ");
        System.out.println("===============================================================");
        System.out.println(" OPSI PILIHAN:"  );
        System.out.println("1. Tampilkan Informasi dan Sample Dataset (Seed 42)");
        System.out.println("2. Evaluasi Performa Sorting (Merge Sort vs Bubble Sort)");
        System.out.println("3. Evaluasi Performa Searching (Fibonacci vs Linear)");
        System.out.println("4. Lakukan Pengujian Mandiri Terintegrasi (Validasi Seluruh Modul)");
        System.out.println("5. Eksekusi Benchmark Menyeluruh (56 Skenario) & Ekspor CSV");
        System.out.println("0. Keluar");
        System.out.println("===============================================================");
    }

    private static void handleDatasetInfo() {
        System.out.println("\n--- Informasi Dataset ---");
        int size = chooseDatasetSize();
        int[] subset = DataGenerator.slicePrefix(MASTER_DATASET, size);
        DataGenerator.printSummary(subset);
    }

    private static void handleSortingDemo() {
        System.out.println("\n--- Evaluasi Performa Sorting ---");
        int size = chooseDatasetSize();
        int[] randomData = DataGenerator.slicePrefix(MASTER_DATASET, size);

        System.out.println("Pilih kondisi awal data:");
        System.out.println("1. Random ");
        System.out.println("2. Ascending ");
        System.out.println("3. Descending");
        int condChoice = readInt("Pilihan kondisi (1-3): ", 1, 3);

        MergeSort mergeSorter = new MergeSort();
        BubbleSort bubbleSorter = new BubbleSort();

        int[] inputData;
        String conditionLabel;
        if (condChoice == 2) {
            inputData = ArrayUtils.cloneArray(randomData);
            mergeSorter.sort(inputData);
            conditionLabel = "Ascending";
        } else if (condChoice == 3) {
            int[] asc = ArrayUtils.cloneArray(randomData);
            mergeSorter.sort(asc);
            inputData = ArrayUtils.reverseCopy(asc);
            conditionLabel = "Descending";
        } else {
            inputData = ArrayUtils.cloneArray(randomData);
            conditionLabel = "Random";
        }

        int[] mergeArr = ArrayUtils.cloneArray(inputData);
        int[] bubbleArr = ArrayUtils.cloneArray(inputData);

        System.out.printf("%nMenjalankan sorting untuk n = %d (Kondisi: %s)...%n", size, conditionLabel);
        System.out.println("Cuplikan Input  : " + formatPreview(inputData, 10));

        SortResult mergeRes = mergeSorter.sort(mergeArr);
        SortResult bubbleRes = bubbleSorter.sort(bubbleArr);

        System.out.println("\n=== Hasil Perbandingan Sorting ===");
        System.out.printf("Merge Sort  -> valid=%s | comp=%d | merges=%d | ns=%d%n",
                mergeRes.isSortedAscending(), mergeRes.getComparisons(),
                mergeRes.getSwapsOrShifts(), mergeRes.getElapsedNanos());
        System.out.printf("Bubble Sort -> valid=%s | comp=%d | swaps=%d | ns=%d%n",
                bubbleRes.isSortedAscending(), bubbleRes.getComparisons(),
                bubbleRes.getSwapsOrShifts(), bubbleRes.getElapsedNanos());
        System.out.println("Cuplikan Output : " + formatPreview(mergeArr, 10));

        if (mergeRes.getElapsedNanos() > 0 && bubbleRes.getElapsedNanos() > 0) {
            if (mergeRes.getElapsedNanos() < bubbleRes.getElapsedNanos()) {
                double ratio = (double) bubbleRes.getElapsedNanos() / mergeRes.getElapsedNanos();
                System.out.printf(Locale.US, "Ringkasan: Merge Sort ~%.2fx lebih cepat pada skenario ini.%n", ratio);
            } else {
                double ratio = (double) mergeRes.getElapsedNanos() / bubbleRes.getElapsedNanos();
                System.out.printf(Locale.US, "Ringkasan: Bubble Sort ~%.2fx lebih cepat pada skenario ini.%n", ratio);
            }
        }
    }

    private static void handleSearchingDemo() {
        System.out.println("\n--- Evaluasi Performa Searching ---");
        int size = chooseDatasetSize();
        int[] sortedData = DataGenerator.slicePrefix(MASTER_DATASET, size);
        new MergeSort().sort(sortedData);

        System.out.printf("Data telah diurutkan ascending (n = %d, min = %d, max = %d).%n",
                size, sortedData[0], sortedData[size - 1]);
        System.out.println("Pilih target pencarian:");
        System.out.printf("1. Target Awal (%d)%n", sortedData[0]);
        System.out.printf("2. Target Tengah (%d)%n", sortedData[size / 2]);
        System.out.printf("3. Target Akhir (%d)%n", sortedData[size - 1]);
        System.out.printf("4. Target Tidak Ada (%d)%n", BenchmarkRunner.TARGET_NOT_FOUND);
        System.out.printf("5. Input Target Sendiri (%d..%d)%n", DataGenerator.NILAI_MIN, DataGenerator.NILAI_MAX);
        int targetChoice = readInt("Pilihan target (1-5): ", 1, 5);

        int target;
        switch (targetChoice) {
            case 1:
                target = sortedData[0];
                break;
            case 2:
                target = sortedData[size / 2];
                break;
            case 3:
                target = sortedData[size - 1];
                break;
            case 4:
                target = BenchmarkRunner.TARGET_NOT_FOUND;
                break;
            default:
                target = readInt("Masukkan nilai target (integer): ", Integer.MIN_VALUE, Integer.MAX_VALUE);
                break;
        }

        FibonacciSearch fibSearcher = new FibonacciSearch();
        LinearSearch linearSearcher = new LinearSearch();

        SearchResult fibRes = fibSearcher.search(sortedData, target);
        SearchResult linearRes = linearSearcher.search(sortedData, target);

        System.out.println("\n=== Hasil Perbandingan Searching ===");
        System.out.printf("Fibonacci Search -> idx=%d | found=%s | comp=%d | ns=%d%n",
                fibRes.getIndex(), fibRes.isFound(), fibRes.getComparisons(), fibRes.getElapsedNanos());
        System.out.printf("Linear Search    -> idx=%d | found=%s | comp=%d | ns=%d%n",
                linearRes.getIndex(), linearRes.isFound(), linearRes.getComparisons(), linearRes.getElapsedNanos());
    }

    private static void handleSelfTest() {
        System.out.println();
        SelfTest.runAll();
    }

    private static void handleFullBenchmark() {
        System.out.println("\nMenjalankan Full Benchmark (24 Sorting + 32 Searching = 56 Skenario)...");
        BenchmarkRunner runner = new BenchmarkRunner();
        CsvExporter exporter = new CsvExporter();

        List<BenchmarkResult> sortingResults = runner.runSortingBenchmarks(MASTER_DATASET);
        List<BenchmarkResult> searchingResults = runner.runSearchingBenchmarks(MASTER_DATASET);

        try {
            Path outputDir = Paths.get("results");
            exporter.exportSorting(sortingResults, outputDir.resolve("benchmark_sorting.csv").toString());
            exporter.exportSearching(searchingResults, outputDir.resolve("benchmark_searching.csv").toString());
            exporter.exportAll(sortingResults, searchingResults, outputDir.resolve("benchmark_all.csv").toString());

            System.out.println("\nEkspor CSV berhasil disimpan di folder: " + outputDir.toAbsolutePath());
            System.out.println(" - benchmark_sorting.csv");
            System.out.println(" - benchmark_searching.csv");
            System.out.println(" - benchmark_all.csv");
        } catch (IllegalStateException e) {
            System.err.println("Gagal mengekspor CSV: " + e.getMessage());
        }
    }

    private static int chooseDatasetSize() {
        int[] sizes = BenchmarkRunner.DEFAULT_SIZES;
        System.out.println("Pilih ukuran dataset:");
        for (int i = 0; i < sizes.length; i++) {
            System.out.printf("%d. %,d elemen%n", i + 1, sizes[i]);
        }
        int idx = readInt("Pilihan ukuran (1-" + sizes.length + "): ", 1, sizes.length);
        return sizes[idx - 1];
    }

    private static String formatPreview(int[] arr, int limit) {
        if (arr == null || arr.length == 0) {
            return "[]";
        }
        int count = Math.min(limit, arr.length);
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(arr[i]);
        }
        if (arr.length > count) {
            sb.append(", ...");
        }
        sb.append("]");
        return sb.toString();
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.printf("Masukkan angka antara %d sampai %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa bilangan bulat. Coba lagi.");
            }
        }
    }
}