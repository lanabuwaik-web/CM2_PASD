public class DoubleLinkedListPembeli02 {
    NodePembeli02 head;
    NodePembeli02 tail;
    int size = 0;
    int nomor = 1;

    public void tambahAntrian(String nama, String noHp) {
        Pembeli02 pb = new Pembeli02(nomor++, nama, noHp);
        NodePembeli02 newNode = new NodePembeli02(null, pb, null);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
        System.out.println("Antrian berhasil ditambahkan!");
    }

    public void cetakAntrian() {
        if (head == null) {
            System.out.println("Antrian kosong!");
            return;
        }
        NodePembeli02 tmp = head;
        while (tmp != null) {
            System.out.println("No: " + tmp.data.noAntrian +
                    " | Nama: " + tmp.data.namaPembeli +
                    " | HP: " + tmp.data.noHp);
            tmp = tmp.next;
        }
    }

    public Pembeli02 hapusAntrian() {
        if (head == null) {
            System.out.println("Antrian kosong!");
            return null;
        }
        Pembeli02 data = head.data;
        head = head.next;

        if (head != null)
            head.prev = null;
        else
            tail = null;

        size--;
        return data;
    }
}
