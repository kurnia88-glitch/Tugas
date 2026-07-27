public class Lagu {

    private String judul;
    private String artis;
    private double durasi; // dalam menit, misal 4.5 = 4 menit 30 detik

    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    public String getJudul() {
        return judul;
    }

    public String getArtis() {
        return artis;
    }

    public double getDurasi() {
        return durasi;
    }

    public void setJudul(String judul) {
        if (judul != null && !judul.trim().isEmpty()) {
            this.judul = judul;
        }
    }

    public void setArtis(String artis) {
        if (artis != null && !artis.trim().isEmpty()) {
            this.artis = artis;
        }
    }

    public void setDurasi(double durasi) {
        if (durasi > 0) {
            this.durasi = durasi;
        }
    }

    private String formatDurasi() {
        int totalDetik = (int) Math.round(durasi * 60);
        int menit = totalDetik / 60;
        int detik = totalDetik % 60;
        return String.format("%02d:%02d", menit, detik);
    }

    public void tampilkanInfo() {
        System.out.println("Judul  : " + judul);
        System.out.println("Artis  : " + artis);
        System.out.println("Durasi : " + formatDurasi());
        System.out.println("-----------------------------");
    }

    public static void main(String[] args) {
        Lagu lagu1 = new Lagu("Bohemian Rhapsody", "Queen", 5.55);
        Lagu lagu2 = new Lagu("Shape of You", "Ed Sheeran", 3.90);

        System.out.println("=== Contoh Pengujian Class Lagu ===");
        lagu1.tampilkanInfo();
        lagu2.tampilkanInfo();

        // Contoh penggunaan setter
        lagu2.setArtis("Ed Sheeran (Remastered)");
        System.out.println("Setelah update artis:");
        lagu2.tampilkanInfo();
    }
}