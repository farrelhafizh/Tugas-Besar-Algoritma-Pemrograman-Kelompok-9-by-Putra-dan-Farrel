package tugasbesaralpro.data;

import tugasbesaralpro.util.ArrayUtils;

import java.util.Random;

public class DataGenerator {

    public static final int STUDI_KASUS = 3; // 3 = Antrean Pasien
    public static final String NAMA_KASUS = "Antrean Pasien";
    public static final String ATRIBUT = "Nomor Antrean";
    public static final int JUMLAH_DATA = 10_000;
    public static final int NILAI_MIN = 1;
    public static final int NILAI_MAX = 10_000;
    public static final long SEED = 42L;

    public static int[] generateDataset() {
        return generate(JUMLAH_DATA, NILAI_MIN, NILAI_MAX, SEED);
    }

    public static int[] generate(int count, int minVal, int maxVal, long seed) {
        if (count < 0 || minVal > maxVal) {
            throw new IllegalArgumentException("Parameter dataset tidak valid");
        }
        Random rand = new Random(seed);
        int[] data = new int[count];
        int span = maxVal - minVal + 1;
        for (int i = 0; i < count; i++) {
            data[i] = minVal + rand.nextInt(span);
        }
        return data;
    }

    public static int[] slicePrefix(int[] source, int n) {
        return ArrayUtils.copyPrefix(source, n);
    }

    public static void printSummary(int[] data) {
        System.out.println("=== INFORMASI DATASET ===");
        System.out.println("Studi Kasus : " + NAMA_KASUS + " (case " + STUDI_KASUS + ")");
        System.out.println("Atribut     : " + ATRIBUT);
        System.out.println("Seed        : " + SEED);
        System.out.println("Jumlah Data : " + data.length);
        System.out.println("Rentang     : " + NILAI_MIN + " - " + NILAI_MAX);

        int preview = Math.min(20, data.length);
        System.out.print("20 data pertama: ");
        for (int i = 0; i < preview; i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(data[i]);
        }
        System.out.println();

        int min = data[0], max = data[0];
        for (int v : data) {
            if (v < min) min = v;
            if (v > max) max = v;
        }
        System.out.println("Nilai minimum : " + min);
        System.out.println("Nilai maksimum: " + max);
    }
}