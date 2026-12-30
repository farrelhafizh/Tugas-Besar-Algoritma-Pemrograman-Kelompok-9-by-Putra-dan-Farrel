# Tugas Besar Algoritma & Pemrograman — Antrean Pasien

Implementasi mandiri, pengujian otomatis, dan analisis perbandingan performa algoritma **Sorting** (**Merge Sort** vs **Bubble Sort**) dan **Searching** (**Fibonacci Search** vs **Linear Search**) menggunakan bahasa Java.

Studi kasus yang digunakan adalah **Antrean Pasien** (`studiKasus = 3`, atribut `Nomor Antrean`) dengan dataset sintetis yang *reproducible* (`seed = 42`, rentang nilai `1..10000`, `10.000` data) pada empat ukuran standar: `n = 100`, `1.000`, `5.000`, dan `10.000`.

---

## Anggota Tim & Pembagian Tugas

| Nama | Username | Peran & Modul Utama |
| :--- | :--- | :--- |
| Muhammad Aqilah Sardi Syaputra 202510370110004 | **`aqilahputra`** | Project Lead, Infrastruktur Repo, `DataGenerator`, `BenchmarkResult`, `BenchmarkRunner`, `CsvExporter`, CLI `Main`, Grafik & Dokumentasi Final |
| Mohammad Farrel Hafizh Al Bintang 202510370110012 | **`farrelhafizh`** | `ArrayUtils`, `SortResult`, `MergeSort`, `BubbleSort`, `SearchResult`, `FibonacciSearch`, `LinearSearch`, `SelfTest` Terpadu, Validasi & Analisis Kompleksitas Sorting/Searching |

---

## Fitur Utama

- **Implementasi Murni dari Nol:** Seluruh algoritma sorting dan searching ditulis mandiri tanpa `Arrays.sort()` atau `Arrays.binarySearch()`, lengkap dengan penghitung jumlah perbandingan (*comparison counter*).
- **Dataset Reproducible & Aman:** Dibangkitkan melalui `DataGenerator` (`seed = 42`) dengan *defensive copy* sebelum pengukuran waktu agar array sumber tidak termutasi.
- **Self-Test Terpadu (`tugasbesaralpro.test.SelfTest`):** Validasi otomatis untuk `DataGenerator`, *edge case* sorting/searching, dan `CsvExporter`.
- **Benchmark Otomatis 56 Skenario (`tugasbesaralpro.benchmark.BenchmarkRunner`):** 24 skenario Sorting (2 algoritma × 4 ukuran × 3 kondisi) + 32 skenario Searching (2 algoritma × 4 ukuran × 4 skenario target), rata-rata 5 kali pengukuran dalam nanodetik dan milidetik.
- **Ekspor CSV & Visualisasi Grafik:** Otomatis mengekspor hasil ke `results/*.csv` dan menghasilkan grafik perbandingan ke `results/charts/*.png` melalui `scripts/generate_charts.py`.
- **Aplikasi CLI Interaktif (`tugasbesaralpro.Main`):** Menu terpadu untuk demo dataset, perbandingan sorting/searching, self-test, dan full benchmark.

---

## Struktur Proyek

```text
TugasBesarAlgoritmaPemrogramanKelompok9byPutradanFarrel/
├── .vscode/
│   └── settings.json                # Konfigurasi sourcePaths & outputPath VS Code
├── docs/
│   ├── analisis_kompleksitas.md     # Analisis teoretis & empiris Sorting + Searching
│   └── panduan_eksekusi.md          # Panduan lengkap kompilasi & eksekusi
├── out/
│   └── tugasbesaralpro/                       # Hasil kompilasi bytecode (.class)
├── results/
│   ├── benchmark_sorting.csv        # 24 skenario benchmark Sorting
│   ├── benchmark_searching.csv      # 32 skenario benchmark Searching
│   ├── benchmark_all.csv            # 56 skenario gabungan
│   └── charts/                      # 4 grafik perbandingan PNG
├── scripts/
│   └── generate_charts.py           # Skrip Python (matplotlib) pembuat grafik
├── src/tugasbesaralpro/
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

Pastikan **JDK 11 atau lebih baru** sudah terpasang. Dari folder root proyek, jalankan perintah berikut di Terminal:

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
| Merge Sort | Random | `1.7795` | `120,545` | PASS |
| Bubble Sort | Random | `153.1020` | `49,988,097` | PASS |
| Merge Sort | Ascending | `0.5686` | `69,008` | PASS |
| Bubble Sort | Ascending | `0.0078` | `9,999` | PASS |
| Merge Sort | Descending | `0.7219` | `67,192` | PASS |
| Bubble Sort | Descending | `112.9145` | `49,995,000` | PASS |

![Perbandingan Waktu Eksekusi Sorting](results/charts/sorting_waktu_vs_ukuran.png)
![Perbandingan Jumlah Comparisons Sorting](results/charts/sorting_perbandingan_vs_ukuran.png)
### 2. Searching (Data Terurut Ascending, `n = 10.000`)

| Algoritma | Skenario Target | Avg Waktu (ns) | Avg Perbandingan | Valid |
| --- | --- | --- | --- | --- |
| Fibonacci Search | Target Awal | `1680.00` | `20.0` | PASS |
| Linear Search | Target Awal | `740.00` | `1.0` | PASS |
| Fibonacci Search | Target Tengah | `1660.00` | `18.0` | PASS |
| Linear Search | Target Tengah | `23560.00` | `5000.0` | PASS |
| Fibonacci Search | Target Akhir | `1640.80` | `7.0` | PASS |
| Linear Search | Target Akhir | `35380.00` | `9998.0` | PASS |
| Fibonacci Search | Target Tidak Ada (10001) | `1860.00` | `19.0` | PASS |
| Linear Search | Target Tidak Ada (10001) | `32020.00` | `10000.0` | PASS |

![Perbandingan Waktu Eksekusi Searching](results/charts/searching_waktu_n10000.png)
![Perbandingan Jumlah Comparisons Searching](results/charts/searching_perbandingan_n10000.png)
---
Pembahasan lengkap mengenai kompleksitas waktu/ruang dan interpretasi data tersedia di [`docs/analisis_kompleksitas.md`](docs/analisis_kompleksitas.md).


