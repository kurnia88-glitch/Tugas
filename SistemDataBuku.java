import java.util.Scanner;

// Class Node untuk menyimpan data buku
class NodeBuku {
    String kodeBuku;
    String judul;
    String penulis;
    NodeBuku next;

    public NodeBuku(String kodeBuku, String judul, String penulis) {
        this.kodeBuku = kodeBuku;
        this.judul = judul;
        this.penulis = penulis;
        this.next = null;
    }
}

// Class LinkedList untuk operasi daftar buku
class LinkedListBuku {
    private NodeBuku head;
    private int totalBuku;

    public LinkedListBuku() {
        this.head = null;
        this.totalBuku = 0;
    }

    // Menambah buku
    public void tambahBuku(String kodeBuku, String judul, String penulis) {
        if (kodeBuku.length() > 5) {
            System.out.println("Gagal: Kode Buku maksimal 5 karakter!");
            return;
        }

        NodeBuku newNode = new NodeBuku(kodeBuku, judul, penulis);
        if (head == null) {
            head = newNode;
        } else {
            NodeBuku temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        totalBuku++;
        System.out.println("Data berhasil ditambahkan!");
    }

    // Menghapus buku
    public void hapusBuku() {
        if (head == null) {
            System.out.println("Tidak ada data untuk dihapus.");
            return;
        }

        if (head.next == null) {
            System.out.println("Buku '" + head.judul + "' berhasil dihapus.");
            head = null;
        } else {
            NodeBuku temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            System.out.println("Buku '" + temp.next.judul + "' berhasil dihapus.");
            temp.next = null;
        }
        totalBuku--;
    }

    // Mencari buku berdasarkan kodeBuku
    public void cariBuku(String kodeBuku) {
        NodeBuku temp = head;
        boolean ditemukan = false;
        
        while (temp != null) {
            if (temp.kodeBuku.equalsIgnoreCase(kodeBuku)) {
                System.out.println("Buku Ditemukan - Kode: " + temp.kodeBuku + 
                                   " | Judul: " + temp.judul + 
                                   " | Penulis: " + temp.penulis);
                ditemukan = true;
                break;
            }
            temp = temp.next;
        }
        if (!ditemukan) {
            System.out.println("Buku tidak ditemukan.");
        }
    }

    // Menampilkan semua buku
    public void tampilkanSemua() {
        if (head == null) {
            System.out.println("Daftar buku kosong.");
            return;
        }

        System.out.println("Daftar Buku:");
        NodeBuku temp = head;
        while (temp != null) {
            System.out.println("Kode: " + temp.kodeBuku + 
                               " | Judul: " + temp.judul + 
                               " | Penulis: " + temp.penulis);
            temp = temp.next;
        }
        System.out.println("Total Buku: " + totalBuku);
    }
}

// Class Main
public class SistemDataBuku {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedListBuku perpustakaan = new LinkedListBuku();
        int pilihan;

        do {
            System.out.println("\n===== SISTEM DATA BUKU =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Hapus Buku");
            System.out.println("3. Cari Buku");
            System.out.println("4. Lihat Semua Buku");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); // Membersihkan buffer

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan Kode Buku: ");
                    String kode = scanner.nextLine();
                    System.out.print("Masukkan Judul: ");
                    String judul = scanner.nextLine();
                    System.out.print("Masukkan Penulis: ");
                    String penulis = scanner.nextLine();
                    perpustakaan.tambahBuku(kode, judul, penulis);
                    break;
                case 2:
                    perpustakaan.hapusBuku();
                    break;
                case 3:
                    System.out.print("Masukkan Kode Buku yang dicari: ");
                    String cariKode = scanner.nextLine();
                    perpustakaan.cariBuku(cariKode);
                    break;
                case 4:
                    perpustakaan.tampilkanSemua();
                    break;
                case 5:
                    System.out.println("Keluar dari program. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 5);
        
        scanner.close();
    }
}