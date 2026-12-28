# Tugas Besar Algoritma & Pemrograman — Antrean Pasien

Implementasi mandiri, pengujian otomatis, dan analisis perbandingan performa algoritma **Sorting** (**Merge Sort** vs **Bubble Sort**) dan **Searching** (**Fibonacci Search** vs **Linear Search**) menggunakan bahasa Java.

Studi kasus yang digunakan adalah **Antrean Pasien** (`studiKasus = 3`, atribut `Nomor Antrean`) dengan dataset sintetis yang *reproducible* (`seed = 42`, rentang nilai `1..10000`, `10.000` data) pada empat ukuran standar: `n = 100`, `1.000`, `5.000`, dan `10.000`.

---

## Anggota Tim & Pembagian Tugas

| Nama | Username | Peran & Modul Utama |
| :--- | :--- | :--- |
| Muhammad Aqilah Sardi Syaputra 202510370110004 | **`aqilahputra`** | Project Lead, Infrastruktur Repo, `DataGenerator`, `BenchmarkResult`, `BenchmarkRunner`, `CsvExporter`, CLI `Main`, Grafik & Dokumentasi Final |
| Muhammad Farrel Hafizh Al Bintang 202510370110012 | **`farrelhafizh`** | `ArrayUtils`, `SortResult`, `MergeSort`, `BubbleSort`, `SearchResult`, `FibonacciSearch`, `LinearSearch`, `SelfTest` Terpadu, Validasi & Analisis Kompleksitas Sorting/Searching |

---

## Fitur Utama

- **Implementasi Murni dari Nol:** Seluruh algoritma sorting dan searching ditulis mandiri tanpa `Arrays.sort()` atau `Arrays.binarySearch()`, lengkap dengan penghitung jumlah perbandingan (*comparison counter*).
- **Dataset Reproducible & Aman:** Dibangkitkan melalui `DataGenerator` (`seed = 42`) dengan *defensive copy* sebelum pengukuran waktu agar array sumber tidak termutasi.
- **Self-Test Terpadu (`tubes.test.SelfTest`):** Validasi otomatis untuk `DataGenerator`, *edge case* sorting/searching, dan `CsvExporter`.
- **Benchmark Otomatis 56 Skenario (`tubes.benchmark.BenchmarkRunner`):** 24 skenario Sorting (2 algoritma × 4 ukuran × 3 kondisi) + 32 skenario Searching (2 algoritma × 4 ukuran × 4 skenario target), rata-rata 5 kali pengukuran dalam nanodetik dan milidetik.
- **Ekspor CSV & Visualisasi Grafik:** Otomatis mengekspor hasil ke `results/*.csv` dan menghasilkan grafik perbandingan ke `results/charts/*.png` melalui `scripts/generate_charts.py`.
- **Aplikasi CLI Interaktif (`tubes.Main`):** Menu terpadu untuk demo dataset, perbandingan sorting/searching, self-test, dan full benchmark.

---

## Struktur Proyek

```text
TugasAlproPuRel/
├── .vscode/
│   └── settings.json                # Konfigurasi sourcePaths & outputPath VS Code
├── docs/
│   ├── analisis_kompleksitas.md     # Analisis teoretis & empiris Sorting + Searching
│   └── panduan_eksekusi.md          # Panduan lengkap kompilasi & eksekusi
├── out/
│   └── tubes/                       # Hasil kompilasi bytecode (.class)
├── results/
│   ├── benchmark_sorting.csv        # 24 skenario benchmark Sorting
│   ├── benchmark_searching.csv      # 32 skenario benchmark Searching
│   ├── benchmark_all.csv            # 56 skenario gabungan
│   └── charts/                      # 4 grafik perbandingan PNG
├── scripts/
│   └── generate_charts.py           # Skrip Python (matplotlib) pembuat grafik
├── src/tubes/
│   ├── Main.java                    # Aplikasi CLI interaktif utama
│   ├── benchmark/
│   │   ├── BenchmarkRunner.java     # Runner benchmark 56 skenario (5x rata-rata)
│   │   └── CsvExporter.java           # Ekspor hasil benchmark ke CSV 11 kolom
│   ├── data/
│   │   └── DataGenerator.java       # Generator 10.000 nomor antrean (seed 42, 1..10000)
│   ├── model/
│   │   ├── BenchmarkResult.java     # Model baris hasil benchmark
│   │   ├── SearchResult.java        # Model hasil pencarian (index, comparisons, ns)
│   │   └── SortResult.java          # Model hasil pengurutan (comparisons, swaps/merges, ns)
│   ├── searching/
│   │   ├── FibonacciSearch.java     # Pencarian deret Fibonacci (O(log n))
│   │   └── LinearSearch.java        # Pencarian sekuensial (O(n))
│   ├── sorting/
│   │   ├── BubbleSort.java          # Pengurutan gelembung dengan early-exit
│   │   └── MergeSort.java           # Pengurutan divide-and-conquer (O(n log n))
│   ├── test/
│   │   └── SelfTest.java            # Pengujian otomatis seluruh modul & CSV
│   └── util/
│       └── ArrayUtils.java          # Utilitas salin, slice, balik, dan cek terurut
└── README.md                        # Dokumentasi utama proyek

```

---

## Cara Cepat Menjalankan

Pastikan **JDK 11 atau lebih baru** sudah terpasang. Dari folder root proyek (`~/Desktop/TugasAlproPuRel`), jalankan perintah berikut di Terminal:

```bash
# 1. Compile seluruh proyek
rm -rf out && mkdir -p out
javac -d out $(find src -name "*.java")

# 2. Jalankan aplikasi CLI interaktif
java -cp out tubes.Main

# 3. Generate grafik dari CSV hasil menu 5
python3 scripts/generate_charts.py

```



---

## Ringkasan Hasil Benchmark (`n = 10.000`)

### 1. Sorting (`Random`, `Ascending`, `Descending`)

| Algoritma | Skenario | Avg Waktu (ms) | Avg Perbandingan | Valid |
| --- | --- | --- | --- | --- |
| Merge Sort | Random | `0.9982` | `120,545` | PASS |
| Bubble Sort | Random | `55.1193` | `49,988,097` | PASS |
| Merge Sort | Ascending | `0.3255` | `69,008` | PASS |
| Bubble Sort | Ascending | `0.0072` | `9,999` | PASS |
| Merge Sort | Descending | `0.4044` | `67,192` | PASS |
| Bubble Sort | Descending | `114.1391` | `49,995,000` | PASS |

![Perbandingan Waktu Eksekusi Sorting](results/charts/sorting_waktu_vs_ukuran.png)
![Perbandingan Jumlah Comparisons Sorting](results/charts/sorting_perbandingan_vs_ukuran.png)
### 2. Searching (Data Terurut Ascending, `n = 10.000`)

| Algoritma | Skenario Target | Avg Waktu (ns) | Avg Perbandingan | Valid |
| --- | --- | --- | --- | --- |
| Fibonacci Search | Target Awal | `1166.80` | `20.0` | PASS |
| Linear Search | Target Awal | `366.80` | `1.0` | PASS |
| Fibonacci Search | Target Tengah | `1308.00` | `18.0` | PASS |
| Linear Search | Target Tengah | `20625.00` | `5000.0` | PASS |
| Fibonacci Search | Target Akhir | `1216.80` | `7.0` | PASS |
| Linear Search | Target Akhir | `30433.20` | `9998.0` | PASS |
| Fibonacci Search | Target Tidak Ada (10001) | `1583.60` | `19.0` | PASS |
| Linear Search | Target Tidak Ada (10001) | `33833.40` | `10000.0` | PASS |

![Perbandingan Waktu Eksekusi Searching](results/charts/searching_waktu_n10000.png)
![Perbandingan Jumlah Comparisons Searching](results/charts/searching_perbandingan_n10000.png)
---

## Data Lengkap Benchmark (56 Skenario)

### A. Sorting (24 Skenario — `results/benchmark_sorting.csv`)

| Ukuran (`n`) | Algoritma | Kondisi | Avg Waktu (ms) | Avg Perbandingan | Valid |
| --- | --- | --- | --- | --- | --- |
| 100 | Merge Sort | Random | `0.0965` | `548` | PASS |
| 100 | Bubble Sort | Random | `0.1933` | `4,884` | PASS |
| 100 | Merge Sort | Ascending | `0.0198` | `356` | PASS |
| 100 | Bubble Sort | Ascending | `0.0043` | `99` | PASS |
| 100 | Merge Sort | Descending | `0.0127` | `317` | PASS |
| 100 | Bubble Sort | Descending | `0.2166` | `4,950` | PASS |
| 1000 | Merge Sort | Random | `0.1566` | `8,731` | PASS |
| 1000 | Bubble Sort | Random | `2.1240` | `499,122` | PASS |
| 1000 | Merge Sort | Ascending | `0.3586` | `5,044` | PASS |
| 1000 | Bubble Sort | Ascending | `0.0155` | `999` | PASS |
| 1000 | Merge Sort | Descending | `0.3509` | `4,963` | PASS |
| 1000 | Bubble Sort | Descending | `1.7413` | `499,500` | PASS |
| 5000 | Merge Sort | Random | `0.9410` | `55,268` | PASS |
| 5000 | Bubble Sort | Random | `20.0653` | `12,493,495` | PASS |
| 5000 | Merge Sort | Ascending | `0.1408` | `32,004` | PASS |
| 5000 | Bubble Sort | Ascending | `0.0036` | `4,999` | PASS |
| 5000 | Merge Sort | Descending | `0.1766` | `30,534` | PASS |
| 5000 | Bubble Sort | Descending | `28.3450` | `12,497,500` | PASS |
| 10000 | Merge Sort | Random | `0.9982` | `120,545` | PASS |
| 10000 | Bubble Sort | Random | `55.1193` | `49,988,097` | PASS |
| 10000 | Merge Sort | Ascending | `0.3255` | `69,008` | PASS |
| 10000 | Bubble Sort | Ascending | `0.0072` | `9,999` | PASS |
| 10000 | Merge Sort | Descending | `0.4044` | `67,192` | PASS |
| 10000 | Bubble Sort | Descending | `114.1391` | `49,995,000` | PASS |

### B. Searching (32 Skenario — `results/benchmark_searching.csv`)

| Ukuran (`n`) | Algoritma | Skenario Target | Avg Waktu (ns) | Avg Perbandingan | Valid |
| --- | --- | --- | --- | --- | --- |
| 100 | Fibonacci Search | Target Awal | `95566.40` | `10.0` | PASS |
| 100 | Linear Search | Target Awal | `1324.80` | `1.0` | PASS |
| 100 | Fibonacci Search | Target Tengah | `1158.80` | `11.0` | PASS |
| 100 | Linear Search | Target Tengah | `1099.80` | `51.0` | PASS |
| 100 | Fibonacci Search | Target Akhir | `666.60` | `4.0` | PASS |
| 100 | Linear Search | Target Akhir | `1625.00` | `100.0` | PASS |
| 100 | Fibonacci Search | Target Tidak Ada | `1033.20` | `10.0` | PASS |
| 100 | Linear Search | Target Tidak Ada | `1758.20` | `100.0` | PASS |
| 1000 | Fibonacci Search | Target Awal | `1083.20` | `16.0` | PASS |
| 1000 | Linear Search | Target Awal | `350.20` | `1.0` | PASS |
| 1000 | Fibonacci Search | Target Tengah | `1133.40` | `15.0` | PASS |
| 1000 | Linear Search | Target Tengah | `6116.40` | `501.0` | PASS |
| 1000 | Fibonacci Search | Target Akhir | `733.60` | `4.0` | PASS |
| 1000 | Linear Search | Target Akhir | `11200.00` | `1000.0` | PASS |
| 1000 | Fibonacci Search | Target Tidak Ada | `1308.40` | `15.0` | PASS |
| 1000 | Linear Search | Target Tidak Ada | `11092.00` | `1000.0` | PASS |
| 5000 | Fibonacci Search | Target Awal | `1066.80` | `18.0` | PASS |
| 5000 | Linear Search | Target Awal | `316.40` | `1.0` | PASS |
| 5000 | Fibonacci Search | Target Tengah | `1375.20` | `18.0` | PASS |
| 5000 | Linear Search | Target Tengah | `26258.40` | `2501.0` | PASS |
| 5000 | Fibonacci Search | Target Akhir | `742.00` | `4.0` | PASS |
| 5000 | Linear Search | Target Akhir | `53008.40` | `4998.0` | PASS |
| 5000 | Fibonacci Search | Target Tidak Ada | `1350.20` | `18.0` | PASS |
| 5000 | Linear Search | Target Tidak Ada | `53433.20` | `5000.0` | PASS |
| 10000 | Fibonacci Search | Target Awal | `1166.80` | `20.0` | PASS |
| 10000 | Linear Search | Target Awal | `366.80` | `1.0` | PASS |
| 10000 | Fibonacci Search | Target Tengah | `1308.00` | `18.0` | PASS |
| 10000 | Linear Search | Target Tengah | `20625.00` | `5000.0` | PASS |
| 10000 | Fibonacci Search | Target Akhir | `1216.80` | `7.0` | PASS |
| 10000 | Linear Search | Target Akhir | `30433.20` | `9998.0` | PASS |
| 10000 | Fibonacci Search | Target Tidak Ada | `1583.60` | `19.0` | PASS |
| 10000 | Linear Search | Target Tidak Ada | `33833.40` | `10000.0` | PASS |



```

```
