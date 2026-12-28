package tugasbesaralpro.model;
import java.util.Locale;
public class BenchmarkResult {

    private final String category;
    private final String algorithm;
    private final int datasetSize;
    private final String scenario;
    private final int measuredRuns;
    private final double avgTimeNs;
    private final double avgTimeMs;
    private final long minTimeNs;
    private final long maxTimeNs;
    private final double avgComparisons;
    private final boolean valid;

    public BenchmarkResult(
            String category,
            String algorithm,
            int datasetSize,
            String scenario,
            int measuredRuns,
            double avgTimeNs,
            double avgTimeMs,
            long minTimeNs,
            long maxTimeNs,
            double avgComparisons,
            boolean valid
    ) {
        this.category = category;
        this.algorithm = algorithm;
        this.datasetSize = datasetSize;
        this.scenario = scenario;
        this.measuredRuns = measuredRuns;
        this.avgTimeNs = avgTimeNs;
        this.avgTimeMs = avgTimeMs;
        this.minTimeNs = minTimeNs;
        this.maxTimeNs = maxTimeNs;
        this.avgComparisons = avgComparisons;
        this.valid = valid;
    }

    public String getCategory() { return category; }
    public String getAlgorithm() { return algorithm; }
    public int getDatasetSize() { return datasetSize; }
    public String getScenario() { return scenario; }
    public int getMeasuredRuns() { return measuredRuns; }
    public double getAvgTimeNs() { return avgTimeNs; }
    public double getAvgTimeMs() { return avgTimeMs; }
    public long getMinTimeNs() { return minTimeNs; }
    public long getMaxTimeNs() { return maxTimeNs; }
    public double getAvgComparisons() { return avgComparisons; }
    public boolean isValid() { return valid; }

    public String toCsvRow() {
        return String.format(
                Locale.US,
                "%s,%s,%d,%s,%d,%.1f,%.4f,%d,%d,%.1f,%s",
                escapeCsv(category),
                escapeCsv(algorithm),
                datasetSize,
                escapeCsv(scenario),
                measuredRuns,
                avgTimeNs,
                avgTimeMs,
                minTimeNs,
                maxTimeNs,
                avgComparisons,
                valid ? "PASS" : "FAIL"
        );
    }

    private static String escapeCsv(String value) {
        if (value == null) return "";
        if (value.indexOf(',') >= 0 || value.indexOf('"') >= 0 || value.indexOf('\n') >= 0) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}