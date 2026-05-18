public class NodePembeli02 {
    Pembeli02 data;
    NodePembeli02 next;
    NodePembeli02 prev;

    public NodePembeli02(NodePembeli02 prev, Pembeli02 data, NodePembeli02 next) {
        this.prev = prev;
        this.data = data;
        this.next = next;
    }
}
