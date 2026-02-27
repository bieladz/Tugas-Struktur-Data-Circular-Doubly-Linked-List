import java.util.Scanner;

class Node {
    String data;
    Node next, prev;
    Node(String data) { this.data = data; }
}

public class Berita1 {
    Node head = null;
    int size = 0;

    void insert(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            head.next = head;
            head.prev = head;
        } else {
            Node last = head.prev;
            last.next = newNode;
            newNode.prev = last;
            newNode.next = head;
            head.prev = newNode;
        }
        size++;
    }

    void delete(int pos) {
        if (head == null || pos < 1 || pos > size) return;
        Node curr = head;
        for (int i = 1; i < pos; i++) curr = curr.next;

        if (size == 1) head = null;
        else {
            curr.prev.next = curr.next;
            curr.next.prev = curr.prev;
            if (curr == head) head = curr.next;
        }
        size--;
    }

    void showForward() throws InterruptedException {
        if (head == null) return;
        Node curr = head;
        for (int i = 0; i < size; i++) {
            System.out.println("[BERITA HARI INI]: " + curr.data);
            Thread.sleep(3000);
            curr = curr.next;
        }
    }

    void showBackward() throws InterruptedException {
        if (head == null) return;
        Node curr = head.prev;
        for (int i = 0; i < size; i++) {
            System.out.println("[BERITA LALU]: " + curr.data);
            Thread.sleep(3000);
            curr = curr.prev;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Berita1 nts = new Berita1();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Insert 2. Hapus 3. Forward 4. Backward 5. Exit");
            int p = sc.nextInt(); sc.nextLine();
            if (p == 1) nts.insert(sc.nextLine());
            else if (p == 2) nts.delete(sc.nextInt());
            else if (p == 3) nts.showForward();
            else if (p == 4) nts.showBackward();
            else break;
        }
    }
}