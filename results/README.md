# Tugas Besar Algoritma & Pemrograman — Antrean Pasien

Implementasi mandiri, pengujian otomatis, dan analisis perbandingan performa algoritma **Sorting** (**Merge Sort** vs **Bubble Sort**) dan **Searching** (**Fibonacci Search** vs **Linear Search**) menggunakan bahasa Java.

Studi kasus yang digunakan adalah **Antrean Pasien** (`studiKasus = 3`, atribut `Nomor Antrean`) dengan dataset sintetis yang *reproducible* (`seed = 42`, rentang nilai `1..10000`, `10.000` data) pada empat ukuran standar: `n = 100`, `1.000`, `5.000`, dan `10.000`.

---

## Anggota Tim & Pembagian Tugas

| Nama | Username | Peran & Modul Utama |
| :--- | :--- | :--- |
| Muhammad Aqilah Sardi Syaputra | **`aqilahputra`** | Project Lead, Infrastruktur Repo, `DataGenerator`, `BenchmarkResult`, `BenchmarkRunner`, `CsvExporter`, CLI `Main`, Grafik & Dokumentasi Final |
| Muhammad Farrel Hafizh Al Bintang | **`farrelhafizh`** | `ArrayUtils`, `SortResult`, `MergeSort`, `BubbleSort`, `SearchResult`, `FibonacciSearch`, `LinearSearch`, `SelfTest` Terpadu, Validasi & Analisis Kompleksitas Sorting/Searching |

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