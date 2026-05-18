public class DoubleLinkedListPesanan02 {
    NodePesanan02 head;
    NodePesanan02 tail;
    int size = 0;
    int totalPendapatan = 0;

    public void tambahPesanan(Pesanan02 ps) {
        NodePesanan02 newNode = new NodePesanan02(null, ps, null);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
        totalPendapatan += ps.harga;
    }

    // SORTING MANUAL (Bubble Sort berdasarkan namaPesanan)
    public void sorting() {
        if (head == null) return;

        boolean swapped;
        do {
            swapped = false;
            NodePesanan02 current = head;
            while (current.next != null) {
                if (current.data.namaPesanan.compareToIgnoreCase(current.next.data.namaPesanan) > 0) {
                    Pesanan02 temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    public void tampilPesanan() {
        if (head == null) {
            System.out.println("Belum ada pesanan.");
            return;
        }

        sorting();

        NodePesanan02 tmp = head;
        while (tmp != null) {
            System.out.println("Kode: " + tmp.data.kodePesanan +
                    " | Nama: " + tmp.data.namaPesanan +
                    " | Harga: " + tmp.data.harga);
            tmp = tmp.next;
        }

        System.out.println("Total Pendapatan: " + totalPendapatan);
    }
}
