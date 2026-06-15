public class Mahasiswa {
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    public String getNama() { return nama; }
    public String getNim() { return nim; }
    public String getJurusan() { return jurusan; }
    
    public double getIpk() { return ipk; }
    public void setIpk(double ipk) { this.ipk = ipk; }

    public String cekKelulusan() {
        if (this.ipk >= 3.00) {
            return "Lulus";
        } else {
            return "Belum Lulus";
        }
    }

    public void updateIpk(double ipkBaru) {
        this.ipk = ipkBaru;
    }

    public String hitungPredikat() {
        if (this.ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (this.ipk >= 3.50 && this.ipk < 3.75) {
            return "Sangat Memuaskan";
        } else if (this.ipk >= 3.00 && this.ipk < 3.50) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + this.nama);
        System.out.println("NIM: " + this.nim);
        System.out.println("Jurusan: " + this.jurusan);
        System.out.println("IPK: " + this.ipk);
        System.out.println("Status: " + cekKelulusan());
        System.out.println("Predikat: " + hitungPredikat());
    }
}