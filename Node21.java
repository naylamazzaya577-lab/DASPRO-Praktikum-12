public class Node21 {
    Mahasiswa21 data;
    Node21 prev;
    Node21 next;

    Node21(Node21 prev, Mahasiswa21 data, Node21 next) {
        this.prev = prev;
        this.data = data;
        this.next = next;
    }

    Node21(Mahasiswa21 data) {
        this.data = data;
    }
}