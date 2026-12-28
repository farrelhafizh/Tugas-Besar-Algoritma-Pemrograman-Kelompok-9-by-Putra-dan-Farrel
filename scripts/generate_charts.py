import csv
import sys
from pathlib import Path

import matplotlib.pyplot as plt
from matplotlib.ticker import FuncFormatter


def resolve_project_dir() -> Path:
    home_project = Path.home() / "TugasAlproPuRel"
    if home_project.exists():
        return home_project
    return Path(__file__).resolve().parent.parent


PROJECT_DIR = resolve_project_dir()
RESULTS_DIR = PROJECT_DIR / "results"
CHARTS_DIR = RESULTS_DIR / "charts"

SIZES = [100, 1000, 5000, 10000]
SIZE_LABELS = ["100", "1k", "5k", "10k"]

SORT_SCENARIOS = ["Random", "Ascending", "Descending"]
SORT_ALGORITHMS = ["Bubble Sort", "Merge Sort"]
SORT_COLORS = {
    "Bubble Sort": "#dc2626",
    "Merge Sort": "#2563eb",
}
SORT_MARKERS = {
    "Bubble Sort": "o",
    "Merge Sort": "s",
}

SEARCH_SCENARIOS = [
    "Target Awal",
    "Target Tengah",
    "Target Akhir",
    "Target Tidak Ada",
]
SEARCH_LABELS = [
    "Target Awal",
    "Target Tengah",
    "Target Akhir",
    "Tidak Ada\n(10001)",
]
SEARCH_ALGORITHMS = ["Linear Search", "Fibonacci Search"]
SEARCH_COLORS = {
    "Linear Search": "#059669",
    "Fibonacci Search": "#d97706",
}


def find_csv(candidates: list[Path], label: str) -> Path:
    for path in candidates:
        if path.exists():
            return path
    searched = "\n  - ".join(str(p) for p in candidates)
    print(f"[ERROR] CSV {label} tidak ditemukan. Sudah dicek:\n  - {searched}", file=sys.stderr)
    sys.exit(1)


def load_csv(file_path: Path) -> list[dict]:
    with file_path.open("r", encoding="utf-8", newline="") as f:
        rows = list(csv.DictReader(f))
    for i, r in enumerate(rows, start=2):
        valid = r.get("valid", "").strip().upper()
        if valid != "PASS":
            raise ValueError(f"Baris {i} pada {file_path.name} tidak valid (valid={valid})")
    return rows


def get_sort_series(rows: list[dict], algorithm: str, scenario: str, metric: str) -> list[float]:
    lookup = {
        int(r["dataset_size"]): float(r[metric])
        for r in rows
        if r["category"].strip() == "Sorting"
        and r["algorithm"].strip() == algorithm
        and r["scenario"].strip() == scenario
    }
    missing = [s for s in SIZES if s not in lookup]
    if missing:
        raise ValueError(f"Data {algorithm} ({scenario}) kurang untuk ukuran: {missing}")
    return [lookup[s] for s in SIZES]


def plot_sorting_metric(rows: list[dict], metric: str, y_label: str, title: str, output_file: Path) -> None:
    fig, axes = plt.subplots(1, 3, figsize=(15, 4.8), sharex=True)
    fig.suptitle(title, fontsize=13, fontweight="bold")

    for ax, scenario in zip(axes, SORT_SCENARIOS):
        max_val = 0.0
        for algo in SORT_ALGORITHMS:
            values = get_sort_series(rows, algo, scenario, metric)
            max_val = max(max_val, max(values))
            ax.plot(
                SIZES,
                values,
                marker=SORT_MARKERS[algo],
                linewidth=2.2,
                markersize=6,
                color=SORT_COLORS[algo],
                label=algo,
            )

        ax.set_title(f"Kondisi: {scenario}", fontsize=11, fontweight="bold")
        ax.set_xlabel("Ukuran Dataset (n)")
        ax.set_ylabel(y_label)
        ax.set_xticks(SIZES)
        ax.set_xticklabels(SIZE_LABELS, fontsize=9)
        ax.grid(True, linestyle="--", alpha=0.45)

        if metric == "avg_comparisons":
            if max_val >= 1_000_000:
                ax.yaxis.set_major_formatter(FuncFormatter(lambda v, _: f"{v / 1_000_000:.1f} jt"))
            else:
                ax.yaxis.set_major_formatter(FuncFormatter(lambda v, _: f"{v:,.0f}"))

        ax.set_ylim(0, max_val * 1.15 if max_val > 0 else 1)
        ax.legend(frameon=True, fontsize=9)

    fig.tight_layout(rect=[0, 0, 1, 0.92])
    fig.savefig(output_file, dpi=150, bbox_inches="tight")
    plt.close(fig)
    print(f"[SAVED] {output_file}")


def plot_searching_bar(rows: list[dict], metric: str, y_label: str, title: str, fmt: str, output_file: Path) -> None:
    target_size = 10000
    x = list(range(len(SEARCH_SCENARIOS)))
    width = 0.36

    fig, ax = plt.subplots(figsize=(10, 5.2))
    max_val = 0.0

    for idx, algo in enumerate(SEARCH_ALGORITHMS):
        values = []
        for scenario in SEARCH_SCENARIOS:
            match = next(
                (
                    r
                    for r in rows
                    if r["category"].strip() == "Searching"
                    and r["algorithm"].strip() == algo
                    and int(r["dataset_size"]) == target_size
                    and r["scenario"].strip() == scenario
                ),
                None,
            )
            if match is None:
                raise ValueError(f"Data searching tidak ditemukan: {algo}, n={target_size}, {scenario}")
            values.append(float(match[metric]))

        max_val = max(max_val, max(values))
        offset = (idx - 0.5) * width
        bars = ax.bar(
            [pos + offset for pos in x],
            values,
            width=width,
            color=SEARCH_COLORS[algo],
            label=algo,
            edgecolor="white",
            linewidth=0.6,
        )
        ax.bar_label(bars, fmt=fmt, padding=3, fontsize=8.5)

    ax.set_title(title, fontsize=12.5, fontweight="bold", pad=12)
    ax.set_xlabel("Skenario Target Pencarian")
    ax.set_ylabel(y_label)
    ax.set_xticks(x)
    ax.set_xticklabels(SEARCH_LABELS, fontsize=9.5)
    ax.set_ylim(0, max_val * 1.2 if max_val > 0 else 1)
    ax.grid(axis="y", linestyle="--", alpha=0.45)
    ax.set_axisbelow(True)
    ax.legend(frameon=True, fontsize=9.5)

    fig.tight_layout()
    fig.savefig(output_file, dpi=150, bbox_inches="tight")
    plt.close(fig)
    print(f"[SAVED] {output_file}")


def main() -> None:
    CHARTS_DIR.mkdir(parents=True, exist_ok=True)

    sorting_csv = find_csv(
        [
            RESULTS_DIR / "benchmark_sorting.csv",
            RESULTS_DIR / "benchmark_sorting_antrean_pasien.csv",
            RESULTS_DIR / "benchmark_sorting_antrean_pasien_2.csv",
            PROJECT_DIR / "benchmark_sorting.csv",
            PROJECT_DIR / "benchmark_sorting_antrean_pasien.csv",
            Path("benchmark_sorting.csv"),
        ],
        "sorting",
    )
    searching_csv = find_csv(
        [
            RESULTS_DIR / "benchmark_searching.csv",
            RESULTS_DIR / "benchmark_searching_antrean_pasien.csv",
            RESULTS_DIR / "benchmark_searching_antrean_pasien_2.csv",
            PROJECT_DIR / "benchmark_searching.csv",
            PROJECT_DIR / "benchmark_searching_antrean_pasien.csv",
            Path("benchmark_searching.csv"),
        ],
        "searching",
    )

    print(f"[INFO] Direktori proyek          : {PROJECT_DIR}")
    print(f"[INFO] Menggunakan sorting CSV  : {sorting_csv}")
    print(f"[INFO] Menggunakan searching CSV : {searching_csv}")
    print(f"[INFO] Folder output PNG       : {CHARTS_DIR}")

    sorting_rows = load_csv(sorting_csv)
    searching_rows = load_csv(searching_csv)

    plot_sorting_metric(
        sorting_rows,
        metric="avg_time_ms",
        y_label="Rata-rata Waktu (ms)",
        title="Perbandingan Waktu Eksekusi Sorting: Bubble Sort vs Merge Sort",
        output_file=CHARTS_DIR / "sorting_waktu_vs_ukuran.png",
    )
    plot_sorting_metric(
        sorting_rows,
        metric="avg_comparisons",
        y_label="Rata-rata Perbandingan",
        title="Perbandingan Jumlah Comparisons Sorting: Bubble Sort vs Merge Sort",
        output_file=CHARTS_DIR / "sorting_perbandingan_vs_ukuran.png",
    )
    plot_searching_bar(
        searching_rows,
        metric="avg_time_ns",
        y_label="Rata-rata Waktu (ns)",
        title="Perbandingan Waktu Eksekusi Searching (n = 10.000)",
        fmt="%.0f",
        output_file=CHARTS_DIR / "searching_waktu_n10000.png",
    )
    plot_searching_bar(
        searching_rows,
        metric="avg_comparisons",
        y_label="Rata-rata Perbandingan",
        title="Perbandingan Jumlah Comparisons Searching (n = 10.000)",
        fmt="%.1f",
        output_file=CHARTS_DIR / "searching_perbandingan_n10000.png",
    )

    print("[DONE] Semua 4 grafik berhasil dibuat.")


if __name__ == "__main__":
    main()