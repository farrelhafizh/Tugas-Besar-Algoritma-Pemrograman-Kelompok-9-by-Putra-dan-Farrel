from pathlib import Path
import matplotlib.pyplot as plt
from matplotlib.ticker import FuncFormatter
import pandas as pd

OUT_DIR = Path("results/charts")
OUT_DIR.mkdir(parents=True, exist_ok=True)

sort_rows = [
    ("Sorting", "Merge Sort", 100, "Random", 5, 99800.0, 0.0998, 85900, 117500, 548.0, "PASS"),
    ("Sorting", "Bubble Sort", 100, "Random", 5, 304700.0, 0.3047, 292900, 321400, 4884.0, "PASS"),
    ("Sorting", "Merge Sort", 100, "Ascending", 5, 33320.0, 0.0333, 8900, 86200, 356.0, "PASS"),
    ("Sorting", "Bubble Sort", 100, "Ascending", 5, 6780.0, 0.0068, 5600, 10400, 99.0, "PASS"),
    ("Sorting", "Merge Sort", 100, "Descending", 5, 13260.0, 0.0133, 9400, 22500, 317.0, "PASS"),
    ("Sorting", "Bubble Sort", 100, "Descending", 5, 365280.0, 0.3653, 362700, 369300, 4950.0, "PASS"),
    ("Sorting", "Merge Sort", 1000, "Random", 5, 190900.0, 0.1909, 173800, 204600, 8731.0, "PASS"),
    ("Sorting", "Bubble Sort", 1000, "Random", 5, 3997460.0, 3.9975, 2800800, 5960100, 499122.0, "PASS"),
    ("Sorting", "Merge Sort", 1000, "Ascending", 5, 559580.0, 0.5596, 497500, 721800, 5044.0, "PASS"),
    ("Sorting", "Bubble Sort", 1000, "Ascending", 5, 29240.0, 0.0292, 27700, 30700, 999.0, "PASS"),
    ("Sorting", "Merge Sort", 1000, "Descending", 5, 679240.0, 0.6792, 667500, 708100, 4963.0, "PASS"),
    ("Sorting", "Bubble Sort", 1000, "Descending", 5, 1972600.0, 1.9726, 1768900, 2272300, 499500.0, "PASS"),
    ("Sorting", "Merge Sort", 5000, "Random", 5, 3066120.0, 3.0661, 3011800, 3142000, 55268.0, "PASS"),
    ("Sorting", "Bubble Sort", 5000, "Random", 5, 20647120.0, 20.6471, 18058900, 24342200, 12493495.0, "PASS"),
    ("Sorting", "Merge Sort", 5000, "Ascending", 5, 267380.0, 0.2674, 197400, 427100, 32004.0, "PASS"),
    ("Sorting", "Bubble Sort", 5000, "Ascending", 5, 4120.0, 0.0041, 2900, 4900, 4999.0, "PASS"),
    ("Sorting", "Merge Sort", 5000, "Descending", 5, 332740.0, 0.3327, 233700, 411300, 30534.0, "PASS"),
    ("Sorting", "Bubble Sort", 5000, "Descending", 5, 29741720.0, 29.7417, 26091800, 32694200, 12497500.0, "PASS"),
    ("Sorting", "Merge Sort", 10000, "Random", 5, 1779480.0, 1.7795, 1681500, 1840300, 120545.0, "PASS"),
    ("Sorting", "Bubble Sort", 10000, "Random", 5, 153102020.0, 153.1020, 141395900, 166113400, 49988097.0, "PASS"),
    ("Sorting", "Merge Sort", 10000, "Ascending", 5, 568580.0, 0.5686, 535700, 621400, 69008.0, "PASS"),
    ("Sorting", "Bubble Sort", 10000, "Ascending", 5, 7820.0, 0.0078, 6800, 8600, 9999.0, "PASS"),
    ("Sorting", "Merge Sort", 10000, "Descending", 5, 721920.0, 0.7219, 665100, 820900, 67192.0, "PASS"),
    ("Sorting", "Bubble Sort", 10000, "Descending", 5, 112914520.0, 112.9145, 102283300, 122575700, 49995000.0, "PASS"),
]

search_rows = [
    ("Searching", "Fibonacci Search", 100, "Target Awal", 5, 2040.0, 0.0020, 700, 6600, 10.0, "PASS"),
    ("Searching", "Linear Search", 100, "Target Awal", 5, 2040.0, 0.0020, 300, 8300, 1.0, "PASS"),
    ("Searching", "Fibonacci Search", 100, "Target Tengah", 5, 1580.0, 0.0016, 800, 3800, 11.0, "PASS"),
    ("Searching", "Linear Search", 100, "Target Tengah", 5, 2020.0, 0.0020, 1400, 3800, 51.0, "PASS"),
    ("Searching", "Fibonacci Search", 100, "Target Akhir", 5, 1400.0, 0.0014, 600, 4000, 4.0, "PASS"),
    ("Searching", "Linear Search", 100, "Target Akhir", 5, 3180.0, 0.0032, 2600, 4700, 100.0, "PASS"),
    ("Searching", "Fibonacci Search", 100, "Target Tidak Ada", 5, 1960.0, 0.0020, 1000, 5100, 10.0, "PASS"),
    ("Searching", "Linear Search", 100, "Target Tidak Ada", 5, 3840.0, 0.0038, 2700, 5600, 100.0, "PASS"),
    ("Searching", "Fibonacci Search", 1000, "Target Awal", 5, 1800.0, 0.0018, 1000, 4100, 16.0, "PASS"),
    ("Searching", "Linear Search", 1000, "Target Awal", 5, 960.0, 0.0010, 400, 2800, 1.0, "PASS"),
    ("Searching", "Fibonacci Search", 1000, "Target Tengah", 5, 2120.0, 0.0021, 1400, 4100, 15.0, "PASS"),
    ("Searching", "Linear Search", 1000, "Target Tengah", 5, 17860.0, 0.0179, 16400, 20200, 501.0, "PASS"),
    ("Searching", "Fibonacci Search", 1000, "Target Akhir", 5, 1620.0, 0.0016, 900, 3900, 4.0, "PASS"),
    ("Searching", "Linear Search", 1000, "Target Akhir", 5, 21700.0, 0.0217, 16500, 35100, 1000.0, "PASS"),
    ("Searching", "Fibonacci Search", 1000, "Target Tidak Ada", 5, 1800.0, 0.0018, 1300, 3200, 15.0, "PASS"),
    ("Searching", "Linear Search", 1000, "Target Tidak Ada", 5, 15960.0, 0.0160, 15300, 18200, 1000.0, "PASS"),
    ("Searching", "Fibonacci Search", 5000, "Target Awal", 5, 1880.0, 0.0019, 1100, 4400, 18.0, "PASS"),
    ("Searching", "Linear Search", 5000, "Target Awal", 5, 680.0, 0.0007, 300, 1900, 1.0, "PASS"),
    ("Searching", "Fibonacci Search", 5000, "Target Tengah", 5, 2840.0, 0.0028, 1700, 4400, 18.0, "PASS"),
    ("Searching", "Linear Search", 5000, "Target Tengah", 5, 36680.0, 0.0367, 33100, 48900, 2501.0, "PASS"),
    ("Searching", "Fibonacci Search", 5000, "Target Akhir", 5, 1420.0, 0.0014, 700, 3400, 4.0, "PASS"),
    ("Searching", "Linear Search", 5000, "Target Akhir", 5, 68960.0, 0.0690, 66300, 79000, 4998.0, "PASS"),
    ("Searching", "Fibonacci Search", 5000, "Target Tidak Ada", 5, 2220.0, 0.0022, 1700, 3900, 18.0, "PASS"),
    ("Searching", "Linear Search", 5000, "Target Tidak Ada", 5, 75520.0, 0.0755, 72700, 80300, 5000.0, "PASS"),
    ("Searching", "Fibonacci Search", 10000, "Target Awal", 5, 1680.0, 0.0017, 1100, 3300, 20.0, "PASS"),
    ("Searching", "Linear Search", 10000, "Target Awal", 5, 740.0, 0.0007, 300, 1900, 1.0, "PASS"),
    ("Searching", "Fibonacci Search", 10000, "Target Tengah", 5, 1660.0, 0.0017, 1100, 3400, 18.0, "PASS"),
    ("Searching", "Linear Search", 10000, "Target Tengah", 5, 25360.0, 0.0254, 17400, 44600, 5000.0, "PASS"),
    ("Searching", "Fibonacci Search", 10000, "Target Akhir", 5, 1640.0, 0.0016, 1100, 3300, 7.0, "PASS"),
    ("Searching", "Linear Search", 10000, "Target Akhir", 5, 35380.0, 0.0354, 29000, 46300, 9998.0, "PASS"),
    ("Searching", "Fibonacci Search", 10000, "Target Tidak Ada", 5, 1860.0, 0.0019, 1300, 3400, 19.0, "PASS"),
    ("Searching", "Linear Search", 10000, "Target Tidak Ada", 5, 32020.0, 0.0320, 29100, 42200, 10000.0, "PASS"),
]

cols = ["category", "algorithm", "dataset_size", "scenario", "measured_runs",
        "avg_time_ns", "avg_time_ms", "min_time_ns", "max_time_ns", "avg_comparisons", "valid"]

df_sort = pd.DataFrame(sort_rows, columns=cols)
df_search = pd.DataFrame(search_rows, columns=cols)

SIZES = [100, 1000, 5000, 10000]
SIZE_LABELS = ["100", "1k", "5k", "10k"]

def plot_sorting(metric, ylabel, title, out_name):
    fig, axes = plt.subplots(1, 3, figsize=(14.5, 4.6), sharex=True)
    fig.suptitle(title, fontsize=13, fontweight="bold")
    styles = {
        "Bubble Sort": {"color": "#dc2626", "marker": "o"},
        "Merge Sort": {"color": "#2563eb", "marker": "s"},
    }
    for ax, scen in zip(axes, ["Random", "Ascending", "Descending"]):
        max_val = 0.0
        for algo in ["Bubble Sort", "Merge Sort"]:
            sub = df_sort[(df_sort["algorithm"] == algo) & (df_sort["scenario"] == scen)].set_index("dataset_size")
            vals = [float(sub.loc[s, metric]) for s in SIZES]
            max_val = max(max_val, max(vals))
            ax.plot(SIZES, vals, linewidth=2.2, markersize=6, label=algo, **styles[algo])
        ax.set_title(f"Kondisi: {scen}", fontsize=11, fontweight="bold")
        ax.set_xlabel("Ukuran Dataset (n)", fontsize=9.5)
        ax.set_ylabel(ylabel, fontsize=9.5)
        ax.set_xticks(SIZES)
        ax.set_xticklabels(SIZE_LABELS, fontsize=9)
        ax.grid(True, linestyle="--", alpha=0.45)
        if metric == "avg_comparisons":
            if max_val >= 1_000_000:
                ax.yaxis.set_major_formatter(FuncFormatter(lambda v, _: f"{v/1_000_000:.1f} jt"))
            else:
                ax.yaxis.set_major_formatter(FuncFormatter(lambda v, _: f"{v:,.0f}"))
        ax.set_ylim(0, max_val * 1.15 if max_val > 0 else 1)
        ax.legend(fontsize=9, frameon=True)
    fig.tight_layout(rect=[0, 0, 1, 0.92])
    fig.savefig(OUT_DIR / out_name, dpi=180, bbox_inches="tight")
    plt.close(fig)

def plot_searching_n10000(metric, ylabel, title, fmt, out_name):
    scenarios = ["Target Awal", "Target Tengah", "Target Akhir", "Target Tidak Ada"]
    labels = ["Target Awal", "Target Tengah", "Target Akhir", "Tidak Ada\n(10001)"]
    algos = ["Linear Search", "Fibonacci Search"]
    colors = {"Linear Search": "#059669", "Fibonacci Search": "#d97706"}
    sub10 = df_search[df_search["dataset_size"] == 10000]
    x = list(range(len(scenarios)))
    width = 0.36
    fig, ax = plt.subplots(figsize=(10.5, 4.8))
    max_val = 0.0
    for i, algo in enumerate(algos):
        vals = [float(sub10[(sub10["algorithm"] == algo) & (sub10["scenario"] == sc)].iloc[0][metric]) for sc in scenarios]
        max_val = max(max_val, max(vals))
        pos = [p + (i - 0.5) * width for p in x]
        bars = ax.bar(pos, vals, width=width, color=colors[algo], label=algo, edgecolor="white")
        ax.bar_label(bars, fmt=fmt, padding=3, fontsize=8.5)
    ax.set_title(title, fontsize=12.5, fontweight="bold", pad=10)
    ax.set_xlabel("Skenario Target Pencarian", fontsize=10)
    ax.set_ylabel(ylabel, fontsize=10)
    ax.set_xticks(x)
    ax.set_xticklabels(labels, fontsize=9.5)
    ax.set_ylim(0, max_val * 1.18 if max_val > 0 else 1)
    ax.grid(axis="y", linestyle="--", alpha=0.45)
    ax.set_axisbelow(True)
    ax.legend(fontsize=9.5, frameon=True)
    fig.tight_layout()
    fig.savefig(OUT_DIR / out_name, dpi=180, bbox_inches="tight")
    plt.close(fig)

if __name__ == "__main__":
    plot_sorting("avg_time_ms", "Rata-rata Waktu (ms)", "Perbandingan Waktu Eksekusi Sorting: Bubble Sort vs Merge Sort", "sorting_waktu_vs_ukuran.png")
    plot_sorting("avg_comparisons", "Rata-rata Perbandingan", "Perbandingan Jumlah Comparisons Sorting: Bubble Sort vs Merge Sort", "sorting_perbandingan_vs_ukuran.png")
    plot_searching_n10000("avg_time_ns", "Rata-rata Waktu (ns)", "Perbandingan Waktu Eksekusi Searching (n = 10.000)", "%.0f", "searching_waktu_n10000.png")
    plot_searching_n10000("avg_comparisons", "Rata-rata Perbandingan", "Perbandingan Jumlah Comparisons Searching (n = 10.000)", "%.1f", "searching_perbandingan_n10000.png")
    print(f"Semua 4 grafik berhasil disimpan di {OUT_DIR}/")
