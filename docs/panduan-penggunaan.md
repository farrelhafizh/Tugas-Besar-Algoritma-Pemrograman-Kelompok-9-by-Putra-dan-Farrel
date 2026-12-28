# Panduan Kompilasi & Eksekusi Proyek

Dokumen ini menjelaskan cara mengompilasi dan menjalankan seluruh modul pada repositori **Tugas Besar Algoritma & Pemrograman — Kelompok 9** (Studi Kasus **Antrean Pasien**, `seed = 42`, rentang nomor antrean `1..10000`, struktur paket `tugasbesaralpro` / `src/Main.java`).

---

## 1. Prasyarat Lingkungan

* **Java Development Kit (JDK):** Versi 11 atau lebih baru (`java -version` dan `javac -version` harus dikenali di terminal).
* **IDE (Opsional):** IntelliJ IDEA atau Visual Studio Code dengan folder `src/` ditandai sebagai *Sources Root*.
* **Python 3 + `matplotlib` (Opsional):** Hanya diperlukan jika ingin membuat ulang grafik dari file CSV.



---

## 2. Menjalankan Lewat Terminal

Jalankan seluruh perintah berikut dari folder root proyek (`Tugas-Besar-Algoritma-Pemrograman-Kelompok-9-by-Putra-dan-Farrel`).

### A. Kompilasi Seluruh Proyek

**PowerShell / Windows:**

```powershell
New-Item -ItemType Directory -Path out -Force | Out-Null
javac -encoding UTF-8 -d out -sourcepath src (Get-ChildItem -Path src -Filter *.java -Recurse | ForEach-Object FullName)

```

**macOS / Linux (zsh / bash):**

```bash
mkdir -p out
javac -encoding UTF-8 -d out -sourcepath src $(find src -name "*.java")

```

### B. Menjalankan Aplikasi CLI Interaktif (Direkomendasikan untuk Demo)

**PowerShell / Windows:**

```powershell
java -cp out Main

```

**macOS / Linux:**

```bash
java -cp out Main

```

Menu yang tersedia di `src/Main.java`:

1. **Tampilkan Informasi dan Sample Dataset (Seed 42):** Menampilkan ringkasan `studiKasus = 3` (*Antrean Pasien*), `min`, `max`, dan 20 data pertama untuk ukuran `100`, `1.000`, `5.000`, atau `10.000`.


2. **Evaluasi Performa Sorting (Merge Sort vs Bubble Sort):** Membandingkan `MergeSort` dan `BubbleSort` (dengan *early-exit*) pada kondisi `Random`, `Ascending`, atau `Descending`.


3. **Evaluasi Performa Searching (Fibonacci vs Linear):** Membandingkan `FibonacciSearch` dan `LinearSearch` pada target standar (`Awal`, `Tengah`, `Akhir`, `10001`) maupun input target manual.


4. **Lakukan Pengujian Mandiri Terintegrasi:** Memverifikasi `DataGenerator`, sorting, searching, dan `CsvExporter` lewat `SelfTest.runAll()`.


5. **Eksekusi Benchmark Menyeluruh (56 Skenario) & Ekspor CSV:** Menjalankan 24 skenario Sorting + 32 skenario Searching (rata-rata 5 kali ukur) dan menyimpan hasilnya ke `results/benchmark_sorting.csv`, `results/benchmark_searching.csv`, serta `results/benchmark_all.csv`.



---

## 3. Menjalankan Modul Secara Terpisah

Jika ingin memanggil kelas tertentu secara langsung tanpa masuk menu interaktif, pastikan kompilasi di Bagian 2A sudah selesai sehingga *bytecode* tersedia di `out/`. (Catatan: `DataGenerator`, `MergeSort`, `BubbleSort`, `FibonacciSearch`, `LinearSearch`, `BenchmarkRunner`, dan `CsvExporter` pada struktur saat ini tidak memiliki `public static void main`, sehingga pemanggilan mandiri biasanya dilakukan lewat `Main` atau `SelfTest`.)

| Tujuan | Kelas / Entrypoint | Catatan Pemanggilan |
| --- | --- | --- |
| Aplikasi CLI Utama | `Main` (`src/Main.java`) | `java -cp out Main`

|
| **Self-Test Terpadu** | `tugasbesaralpro.test.SelfTest` | Dipanggil dari menu 4 di `Main` (`SelfTest.runAll()`)

|
| Generator Dataset | `tugasbesaralpro.data.DataGenerator` | Dipanggil via `Main` / `SelfTest`

|
| Sorting | `tugasbesaralpro.sorting.MergeSort`, `BubbleSort` | Dipanggil via `Main` / `SelfTest`

|
| Searching | `tugasbesaralpro.searching.FibonacciSearch`, `LinearSearch` | Dipanggil via `Main` / `SelfTest`

|
| Benchmark & Ekspor CSV | `tugasbesaralpro.benchmark.BenchmarkRunner`, `CsvExporter` | Dipanggil dari menu 5 di `Main`

|

---

## 4. Menjalankan Lewat IntelliJ IDEA

1. Buka folder proyek di IntelliJ IDEA (file modul `.iml` sudah tersedia di root).


2. Pastikan folder `src` berwarna biru (*Sources Root*). Jika belum, klik kanan `src` → **Mark Directory as → Sources Root**.
3. Buka `src/Main.java` lalu klik ikon panah hijau **Run** di samping `public static void main`.



---

## 5. Regenerasi Grafik Benchmark (Python)

Apabila file CSV di folder `results/` diperbarui lewat menu benchmark, grafik PNG dapat dibuat ulang dengan perintah:

**PowerShell / Windows:**

```powershell
python -m pip install matplotlib
python scripts/generate_charts.py

```

**macOS / Linux:**

```bash
python3 -m pip install matplotlib
python3 scripts/generate_charts.py

```

Empat file grafik akan otomatis diperbarui di dalam folder `results/charts/`:

* `sorting_waktu_vs_ukuran.png`
* `sorting_perbandingan_vs_ukuran.png`
* `searching_waktu_n10000.png`
* `searching_perbandingan_n10000.png`
