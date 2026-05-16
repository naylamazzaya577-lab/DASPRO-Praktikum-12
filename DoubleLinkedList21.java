public class DoubleLinkedList21 {
    Node21 head;
    Node21 tail;
    int size;
public DoubleLinkedList21() {
        head = null;
        tail = null;
        size = 0;
    }
public boolean isEmpty() {
        return head == null;
    }
public void addFirst(Mahasiswa21 item) {
        if (isEmpty()) {
            head = tail = new Node21(null, item, null);
        } else {
            Node21 newNode = new Node21(null, item, head);
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }
public void addLast(Mahasiswa21 item) {
        if (isEmpty()) {
            addFirst(item);
        } else {
            Node21 newNode = new Node21(tail, item, null);
            tail.next = newNode;
            tail = newNode;
            size++;
        }
    }
public void insertAfter(String keyNim, Mahasiswa21 data) {
        Node21 current = head;

        while (current != null && !current.data.nim.equals(keyNim)) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Data dengan NIM " + keyNim + " tidak ditemukan.");
            return;
        }

        Node21 newNode = new Node21(data);

        // jika current adalah tail, node baru ditambahkan di akhir
        if (current == tail) {
            newNode.prev = current;
            current.next = newNode;
            tail = newNode;
        } else { // node baru disisipkan di tengah
            newNode.prev = current;
            newNode.next = current.next;
            current.next.prev = newNode;
            current.next = newNode;
        }
        size++;
        System.out.println("Data berhasil disisipkan setelah NIM " + keyNim);
    }

public void print() {
        if (isEmpty()) {
            System.out.println("Linked List masih kosong.");
            return;
        }

        Node21 current = head;
        while (current != null) {
            current.data.tampil();
            current = current.next;
        }
    }
public void removeFirst() {
    if (isEmpty()) {
        System.out.println("Linked List kosong, tidak dapat dihapus!");
    } else {
        Mahasiswa21 dataHapus = head.data;

        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }

        size--;

        System.out.println("Data yang terhapus adalah:");
        dataHapus.tampil();
    }
}
public void removeLast() {
    if (isEmpty()) {
        System.out.println("Linked List kosong, tidak dapat dihapus!");
    } else {
        Mahasiswa21 dataHapus = tail.data;

        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }

        size--;

        System.out.println("Data yang terhapus adalah:");
        dataHapus.tampil();
    }
}
public void printReverse() {
    if (isEmpty()) {
        System.out.println("Linked List masih kosong");
    } else {
        Node21 current = tail;

        System.out.println("Isi Linked List dari belakang:");

        while (current != null) {
            current.data.tampil();
            current = current.prev;
        }
    }
}
}