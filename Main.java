import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        DoubleLinkedListPembeli02 antrian = new DoubleLinkedListPembeli02();
        DoubleLinkedListPesanan02 pesanan = new DoubleLinkedListPesanan02();

        int pilih;

        do {
            System.out.println("\n=== SISTEM ANTRIAN ROYAL DELISH ===");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Cetak Antrian");
            System.out.println("3. Hapus Antrian & Input Pesanan");
            System.out.println("4. Laporan Pesanan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Nama Pembeli: ");
                    String nama = sc.nextLine();
                    System.out.print("No HP: ");
                    String hp = sc.nextLine();
                    antrian.tambahAntrian(nama, hp);
                    break;

                case 2:
                    antrian.cetakAntrian();
                    break;

                case 3:
                    Pembeli02 pb = antrian.hapusAntrian();
                    if (pb != null) {
                        System.out.println("Pembeli: " + pb.namaPembeli);
                        System.out.print("Kode Pesanan: ");
                        int kode = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Nama Pesanan: ");
                        String namaPesanan = sc.nextLine();
                        System.out.print("Harga: ");
                        int harga = sc.nextInt();

                        Pesanan02 ps = new Pesanan02(kode, namaPesanan, harga);
                        pesanan.tambahPesanan(ps);
                    }
                    break;

                case 4:
                    pesanan.tampilPesanan();
                    break;

                case 5:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Menu tidak tersedia.");
            }

        } while (pilih != 5);
    }
}
