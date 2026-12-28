## 1. Analisis Kompleksitas

| Algoritma | Best Case | Average Case | Worst Case | Ruang Tambahan |
| :--- | :---: | :---: | :---: | :---: |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) |
| Bubble Sort (early-exit) | O(n) | O(n^2) | O(n^2) | O(1) |
| Fibonacci Search | O(1) | O(log n) | O(log n) | O(1) |
| Linear Search | O(1) | O(n) | O(n) | O(1) |

Pada Bubble Sort, kondisi terburuk (Descending) menghasilkan tepat n(n - 1)/2 perbandingan, sehingga untuk n = 10.000 diperoleh 49.995.000 perbandingan—persis sama dengan hasil CSV. Pada kondisi Ascending, mekanisme early-exit menghentikan algoritma setelah satu lintasan (n - 1 = 9.999 perbandingan). Sebaliknya, Merge Sort mempertahankan pertumbuhan O(n log n) dengan sekitar 67.192 sampai 120.545 perbandingan pada n = 10.000 dengan konsekuensi ruang tambahan O(n) untuk array sementara.

Pada sisi pencarian, Fibonacci Search hanya memerlukan O(log n) perbandingan (7 hingga 20 perbandingan pada n = 10.000), sedangkan Linear Search tumbuh lurus O(n) dari 1 perbandingan (Target Awal) menjadi 5.000 (Target Tengah), 9.998 (Target Akhir), dan 10.000 (Target Tidak Ada).

## 2. Analisis Hasil

### 2.1 Sorting

Pada data acak (Random) berukuran n = 10.000, Merge Sort menyelesaikan pengurutan dalam 0,9982 ms (120.545 perbandingan), jauh lebih cepat dibandingkan Bubble Sort yang membutuhkan 55,1193 ms (49.988.097 perbandingan). Pada kondisi Descending, selisihnya semakin lebar: Merge Sort hanya memerlukan 0,4044 ms (67.192 perbandingan) sedangkan Bubble Sort memerlukan 114,1391 ms (49.995.000 perbandingan).

Satu-satunya kondisi di mana Bubble Sort lebih unggul adalah data yang sudah terurut menaik (Ascending), di mana Bubble Sort selesai dalam 0,0072 ms (9.999 perbandingan) dibandingkan Merge Sort yang memerlukan 0,3255 ms (69.008 perbandingan) karena Merge Sort tetap menjalankan pembagian dan penggabungan penuh.

### 2.2 Searching

Pada n = 10.000, Linear Search hanya unggul saat target berada tepat di indeks awal (366,80 ns; 1 perbandingan) dibandingkan Fibonacci Search (1.166,80 ns; 20 perbandingan). Untuk skenario lain, Fibonacci Search jauh lebih cepat: Target Tengah (1.308,00 ns vs 20.625,00 ns), Target Akhir (1.216,80 ns vs 30.433,20 ns), dan Target Tidak Ada (1.583,60 ns vs 33.833,40 ns). Pada data n = 100 Target Awal tercatat lonjakan waktu awal Fibonacci Search (95.566,40 ns) yang wajar terjadi akibat overhead inisialisasi/JIT saat awal eksekusi JVM.

### 2.3 Perbandingan Karakteristik

| Aspek | Bubble Sort | Merge Sort |
| :--- | :--- | :--- |
| Operasi utama | Menukar elemen bertetangga | Divide & Conquer (split + merge) |
| Stabil | Ya | Ya |
| In-place | Ya (O(1)) | Tidak (O(n)) |
| Paling sesuai | Data kecil atau sudah terurut | Data besar, acak, atau terbalik |

| Aspek | Linear Search | Fibonacci Search |
| :--- | :--- | :--- |
| Prasyarat | Tidak ada | Data terurut ascending |
| Strategi | Telusur berurutan | Pembagian deret Fibonacci |
| Paling sesuai | Data acak, pencarian sesekali | Data besar terurut, pencarian berulang |

## 3. Kesimpulan

- Merge Sort jauh lebih efisien dibandingkan Bubble Sort untuk data antrean pasien berukuran besar pada kondisi Random (0,9982 ms vs 55,1193 ms pada n = 10.000) dan Descending (0,4044 ms vs 114,1391 ms).
- Bubble Sort dengan early-exit hanya lebih ringan apabila data sudah terurut Ascending (0,0072 ms; 9.999 perbandingan).
- Fibonacci Search sangat konsisten pada data terurut (7 sampai 20 perbandingan pada n = 10.000), sedangkan Linear Search hanya praktis bila data belum terurut atau target berada di indeks awal.
- Untuk sistem pengelolaan antrean pasien yang sering melakukan pencarian pada ribuan nomor, pasangan terbaik adalah menjaga data terurut dengan Merge Sort dan melakukan pencarian dengan Fibonacci Search.
```[cite: 54, 55]