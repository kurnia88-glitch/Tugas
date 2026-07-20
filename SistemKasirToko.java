import java.util.Scanner;

// Class Node untuk menyimpan data pelanggan
class NodePelanggan {
    String nomorAntrian;
    String namaPelanggan;
    int totalBelanja;
    NodePelanggan next;

    public NodePelanggan(String nomorAntrian, String namaPelanggan, int totalBelanja) {
        this.nomorAntrian = nomorAntrian;
        this.namaPelanggan = namaPelanggan;
        this.totalBelanja = totalBelanja;
        this.next = null;
    }
}

// Class Queue untuk Antrian Pelanggan
class QueueKasir {
    private NodePelanggan front, rear;

    public QueueKasir() {
        this.front = this.rear = null;
    }

    public void enqueue(String nomorAntrian, String namaPelanggan, int totalBelanja) {
        NodePelanggan newNode = new NodePelanggan(nomorAntrian, namaPelanggan, totalBelanja);
        if (this.rear == null) {
            this.front = this.rear = newNode;
        } else {
            this.rear.next = newNode;
            this.rear = newNode;
        }
        System.out.println("Data pelanggan ditambahkan ke antrian!");
    }

    public NodePelanggan dequeue() {
        if (this.front == null) {
            return null;
        }
        NodePelanggan temp = this.front;
        this.front = this.front.next;
        if (this.front == null) {
            this.rear = null;
        }
        return temp;
    }

    public void tampilkanAntrian() {
        if (this.front == null) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.println("Daftar Antrian Saat Ini:");
        NodePelanggan temp = this.front;
        while (temp != null) {
            System.out.println("- [" + temp.nomorAntrian + "] " + temp.namaPelanggan + " (Rp " + temp.totalBelanja + ")");
            temp = temp.next;
        }
    }
    
    public boolean isEmpty() {
        return this.front == null;
    }
}

// Class Stack untuk Riwayat Transaksi
class StackTransaksi {
    private NodePelanggan top;

    public StackTransaksi() {
        this.top = null;
    }

    public void push(NodePelanggan pelanggan) {
        NodePelanggan newNode = new NodePelanggan(pelanggan.nomorAntrian, pelanggan.namaPelanggan, pelanggan.totalBelanja);
        newNode.next = top;
        top = newNode;
    }

    public void tampilkanRiwayat() {
        if (top == null) {
            System.out.println("Belum ada riwayat transaksi.");
            return;
        }
        System.out.println("Riwayat Transaksi (Terbaru ke Lama):");
        NodePelanggan temp = top;
        while (temp != null) {
            System.out.println("- [" + temp.nomorAntrian + "] " + temp.namaPelanggan + " | Total: Rp " + temp.totalBelanja);
            temp = temp.next;
        }
    }
}

// Class Main
public class SistemKasirToko {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        QueueKasir antrian = new QueueKasir();
        StackTransaksi riwayat = new StackTransaksi();
        int pilihan;

        do {
            System.out.println("\n=== SISTEM KASIR TOKO ===");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Layani Pelanggan");
            System.out.println("3. Tampilkan Antrian");
            System.out.println("4. Lihat Riwayat Transaksi");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); 

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan Nomor Antrian: ");
                    String nomor = scanner.nextLine();
                    System.out.print("Masukkan Nama Pelanggan: ");
                    String nama = scanner.nextLine();
                    System.out.print("Masukkan Total Belanja: ");
                    int total = scanner.nextInt();
                    scanner.nextLine(); 
                    
                    antrian.enqueue(nomor, nama, total);
                    break;
                case 2:
                    if (antrian.isEmpty()) {
                        System.out.println("Tidak ada pelanggan dalam antrian.");
                    } else {
                        NodePelanggan dilayani = antrian.dequeue();
                        System.out.println("Melayani pelanggan " + dilayani.nomorAntrian + " (" + dilayani.namaPelanggan + ")");
                        riwayat.push(dilayani); 
                        System.out.println("Transaksi disimpan ke riwayat.");
                    }
                    break;
                case 3:
                    antrian.tampilkanAntrian();
                    break;
                case 4:
                    riwayat.tampilkanRiwayat();
                    break;
                case 5:
                    System.out.println("Keluar dari program. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan menu tidak valid!");
            }
        } while (pilihan != 5);
        
        scanner.close();
    }
}