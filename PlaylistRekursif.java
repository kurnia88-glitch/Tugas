/*
 * Tugas Kelompok 3 - Data Structures and Algorithm Analysis (COSC6025)
 * Group 1 :
 * DANISCH ASWANDA MAULANA SUBKHAN (2902772113)
 * JUSTIN DERYL FERDINAND (2902786781)
 * MUHAMMAD AKBAR ALKADRI (2902768192)
 * REHO KURNIA (2902763260)
 *
 * Soal No.1: Implementasi Fungsi Rekursif Dasar (Bobot 40%)
 * - totalDurasi()          : menghitung total seluruh durasi lagu
 * - tampilkanMundur()      : menampilkan lagu dari akhir ke awal
 * - cariDurasiTerpanjang() : mencari lagu dengan durasi terpanjang
 *
 * Class Lagu digunakan kembali dari Tugas Kelompok 1.
 */
public class PlaylistRekursif {

    private Lagu[] playlist;

    public PlaylistRekursif(Lagu[] playlist) {
        this.playlist = playlist;
    }

    /**
     * totalDurasi
     * Tujuan: menjumlahkan seluruh durasi lagu dalam array secara rekursif.
     * Base case: n == 0 -> tidak ada lagu tersisa untuk dijumlahkan, hasil 0.
     * Recursive case: durasi lagu ke-(n-1) ditambah hasil totalDurasi untuk n-1 lagu sebelumnya.
     * Kompleksitas waktu: O(n) -> setiap elemen array diproses tepat satu kali, dengan n adalah jumlah pemanggilan rekursif berbanding lurus jumlah lagu.
     */
    static double totalDurasi(Lagu[] list, int n) {
        // base case
        if (n == 0) {
            return 0;
        }
        // recursive case: durasi lagu terakhir (index n-1) + total sisa lagu sebelumnya
        return list[n - 1].getDurasi() + totalDurasi(list, n - 1);
    }

    /**
     * tampilkanMundur
     * Tujuan: mencetak daftar lagu dari indeks terakhir ke indeks pertama (reverse traversal).
     * Base case: index < 0 -> sudah melewati elemen pertama, tidak ada lagi yang dicetak.
     * Recursive case: cetak lagu pada index saat ini, lalu panggil ulang untuk index - 1.
     * Kompleksitas waktu: O(n) -> setiap lagu dikunjungi dan dicetak tepat satu kali.
     */
    static void tampilkanMundur(Lagu[] list, int index) {
        // base case
        if (index < 0) {
            return;
        }
        // proses elemen saat ini (dari belakang)
        System.out.println((index + 1) + ". " + list[index].getJudul());
        // recursive case: lanjut ke index sebelumnya
        tampilkanMundur(list, index - 1);
    }

    /**
     * cariDurasiTerpanjang
     * Tujuan: mencari indeks lagu dengan durasi terpanjang dalam playlist secara rekursif.
     * Base case: index == 0 -> lagu pertama dianggap sementara sebagai yang terpanjang, dikembalikan sebagai titik awal perbandingan.
     * Recursive case: bandingkan durasi lagu pada index saat ini dengan hasil pencarian terpanjang dari sisa lagu sebelumnya (0..index-1), kembalikan indeks yang lebih besar.
     * Kompleksitas waktu: O(n) -> setiap lagu dibandingkan tepat satu kali sepanjang rekursi.
     * Catatan: fungsi mengembalikan INDEX lagu terpanjang (bukan nilai durasi), agar judul & artis lagu tersebut bisa ditampilkan oleh pemanggil.
     */
    static int cariDurasiTerpanjang(Lagu[] list, int index) {
        // base case: hanya ada satu lagu yang dipertimbangkan (index ke-0)
        if (index == 0) {
            return 0;
        }
        // recursive case: cari indeks terpanjang dari 0..index-1 terlebih dahulu
        int indeksTerpanjangSebelumnya = cariDurasiTerpanjang(list, index - 1);

        // bandingkan lagu saat ini dengan hasil terpanjang sebelumnya
        if (list[index].getDurasi() > list[indeksTerpanjangSebelumnya].getDurasi()) {
            return index;
        } else {
            return indeksTerpanjangSebelumnya;
        }
    }

    public static void main(String[] args) {
        // contoh data playlist
        Lagu[] playlist = {
                new Lagu("Perfect", "Ed Sheeran", 4.23),
                new Lagu("Shivers", "Ed Sheeran", 3.50),
                new Lagu("Fix You", "Coldplay", 4.52),
                new Lagu("Yellow", "Coldplay", 4.29),
                new Lagu("Viva La Vida", "Coldplay", 4.02)
        };

        int n = playlist.length;

        System.out.println("=== ANALISIS REKURSIF PLAYLIST ===");
        System.out.println("Jumlah lagu : " + n);

        // totalDurasi()
        long startTotal = System.nanoTime();
        double total = totalDurasi(playlist, n);
        long endTotal = System.nanoTime();
        System.out.printf("Total durasi : %.2f menit%n", total);

        // cariDurasiTerpanjang()
        long startTerpanjang = System.nanoTime();
        int idxTerpanjang = cariDurasiTerpanjang(playlist, n - 1);
        long endTerpanjang = System.nanoTime();
        System.out.printf("Lagu terpanjang : \"%s\" - %s (%.2f menit)%n",
                playlist[idxTerpanjang].getJudul(),
                playlist[idxTerpanjang].getArtis(),
                playlist[idxTerpanjang].getDurasi());

        // tampilkanMundur()
        System.out.println("Daftar lagu (ditampilkan terbalik):");
        long startMundur = System.nanoTime();
        tampilkanMundur(playlist, n - 1);
        long endMundur = System.nanoTime();

        // hasil pengukuran waktu eksekusi
        System.out.println();
        System.out.printf("Execution Time (totalDurasi): %.3f ms%n", (endTotal - startTotal) / 1_000_000.0);
        System.out.printf("Execution Time (tampilkanMundur): %.3f ms%n", (endMundur - startMundur) / 1_000_000.0);
        System.out.printf("Execution Time (cariDurasiTerpanjang): %.3f ms%n", (endTerpanjang - startTerpanjang) / 1_000_000.0);
    }
}