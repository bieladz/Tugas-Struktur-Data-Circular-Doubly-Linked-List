import java.util.Scanner;

class Node {
    String data;
    Node next, prev;
    Node(String data) { this.data = data; }
}

public class Berita {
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
        Berita nts = new Berita();
        Scanner sc = new Scanner(System.in);
        while (true) {
           System.out.println("MENU:");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Forward");
            System.out.println("4. Backward");
            System.out.println("5. Exit");
            System.out.print("Pilih menu (1-5): ");
            int p = sc.nextInt(); sc.nextLine();

            if (p == 1) {
             System.out.println("\n Masukkan Teks Berita: ");
             String berita = sc.nextLine();
            nts.insert(berita);
            }
            else if (p == 2) {
                System.out.println("\n Masukkan nomor urut berita yang ingin dihapus: ");
                int nomor = sc.nextInt();
                sc.nextLine();
                nts.delete(nomor);
            }
            else if (p == 3) nts.showForward();
            else if (p == 4) nts.showBackward();
            else break;
    }
}
}