/*
 * Tugas Kelompok 3 - Data Structures and Algorithm Analysis (COSC6025)
 * Group 1 :
 *   DANISCH ASWANDA MAULANA SUBKHAN (2902772113)
 *   JUSTIN DERYL FERDINAND          (2902786781)
 *   MUHAMMAD AKBAR ALKADRI          (2902768192)
 *   REHO KURNIA                     (2902763260)
 *
 * Soal No.3: Eksperimen Pengukuran Waktu Eksekusi (Bobot 20%) - Justin Deryl
 */
 
public class EksperimenWaktu {

    static final int REPS   = 200_000; // pengulangan tiap pengukuran
    static final int TRIALS = 7;        // banyak percobaan, diambil minimum

    // "penampung" hasil agar loop tidak dibuang oleh optimizer JIT
    static double sink = 0;
  
    static void traversalDiam(Lagu[] list, int index) {
        if (index < 0) return;                 // base case
        sink += list[index].getDurasi();       // "pekerjaan" pengganti print
        traversalDiam(list, index - 1);        // recursive case
    }

    // ---- Pengukur masing-masing fungsi: REPS kali, hasil dalam ms ----
    static double ukurTotalDurasi(Lagu[] list, int n) {
        long start = System.nanoTime();
        for (int i = 0; i < REPS; i++) sink += PlaylistRekursif.totalDurasi(list, n);
        return (System.nanoTime() - start) / 1_000_000.0; // ns -> ms
    }

    static double ukurTampilkanMundur(Lagu[] list, int n) {
        long start = System.nanoTime();
        for (int i = 0; i < REPS; i++) traversalDiam(list, n - 1);
        return (System.nanoTime() - start) / 1_000_000.0;
    }

    static double ukurCariTerpanjang(Lagu[] list, int n) {
        long start = System.nanoTime();
        for (int i = 0; i < REPS; i++) sink += PlaylistRekursif.cariDurasiTerpanjang(list, n - 1);
        return (System.nanoTime() - start) / 1_000_000.0;
    }

    // Membuat playlist berisi n lagu (data contoh diputar berulang).
    static Lagu[] buatPlaylist(int n) {
        Lagu[] sumber = {
            new Lagu("Perfect", "Ed Sheeran", 4.23),
            new Lagu("Shivers", "Ed Sheeran", 3.50),
            new Lagu("Fix You", "Coldplay", 4.52),
            new Lagu("Yellow", "Coldplay", 4.29),
            new Lagu("Viva La Vida", "Coldplay", 4.02),
            new Lagu("Photograph", "Ed Sheeran", 4.19),
            new Lagu("The Scientist", "Coldplay", 5.09),
            new Lagu("Castle on the Hill", "Ed Sheeran", 4.21),
            new Lagu("Paradise", "Coldplay", 4.38),
            new Lagu("Thinking Out Loud", "Ed Sheeran", 4.41),
        };
        Lagu[] playlist = new Lagu[n];
        for (int i = 0; i < n; i++) playlist[i] = sumber[i % sumber.length];
        return playlist;
    }

    public static void main(String[] args) {
        // Warm-up: "memanaskan" JIT compiler agar tidak mengganggu pengukuran
        for (int i = 0; i < 200_000; i++) {
            Lagu[] w = buatPlaylist(10);
            sink += PlaylistRekursif.totalDurasi(w, 10);
            traversalDiam(w, 9);
            sink += PlaylistRekursif.cariDurasiTerpanjang(w, 9);
        }

        int[] ukuran = {3, 5, 10};
        System.out.println("=== EKSPERIMEN WAKTU EKSEKUSI (Soal 3) ===");
        System.out.println("Metode: " + REPS + " pengulangan x " + TRIALS
                + " percobaan, diambil nilai minimum.");
        System.out.println();
        System.out.printf("%-6s | %-16s | %-18s | %-22s%n",
                "n", "totalDurasi()", "tampilkanMundur()", "cariDurasiTerpanjang()");
        System.out.println("-------|------------------|--------------------|------------------------");

        for (int n : ukuran) {
            Lagu[] list = buatPlaylist(n);
            double t1 = Double.MAX_VALUE, t2 = Double.MAX_VALUE, t3 = Double.MAX_VALUE;
            for (int t = 0; t < TRIALS; t++) {
                t1 = Math.min(t1, ukurTotalDurasi(list, n));
                t2 = Math.min(t2, ukurTampilkanMundur(list, n));
                t3 = Math.min(t3, ukurCariTerpanjang(list, n));
            }
            System.out.printf("%-6d | %12.3f ms  | %14.3f ms  | %18.3f ms%n", n, t1, t2, t3);
        }

        System.out.println();
        System.out.println("Catatan: waktu total untuk " + REPS + " pengulangan.");
    }
}