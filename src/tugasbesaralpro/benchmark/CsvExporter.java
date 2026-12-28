package tugasbesaralpro.benchmark;

import tugasbesaralpro.model.BenchmarkResult;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class CsvExporter {

    public static final String CSV_HEADER =
            "category,algorithm,dataset_size,scenario,measured_runs,"
                    + "avg_time_ns,avg_time_ms,min_time_ns,max_time_ns,avg_comparisons,valid";

    public void exportSorting(List<BenchmarkResult> results, String filePath) {
        export(results, Paths.get(filePath));
    }

    public void exportSearching(List<BenchmarkResult> results, String filePath) {
        export(results, Paths.get(filePath));
    }

    public void exportAll(List<BenchmarkResult> sorting, List<BenchmarkResult> searching, String filePath) {
        List<BenchmarkResult> combined = new ArrayList<>();
        if (sorting != null) combined.addAll(sorting);
        if (searching != null) combined.addAll(searching);
        export(combined, Paths.get(filePath));
    }

    public void export(List<BenchmarkResult> results, Path path) {
        try {
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }
            try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
                writer.write(CSV_HEADER);
                writer.newLine();
                if (results != null) {
                    for (BenchmarkResult r : results) {
                        writer.write(r.toCsvRow());
                        writer.newLine();
                    }
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Gagal mengekspor CSV ke " + path, e);
        }
    }
}