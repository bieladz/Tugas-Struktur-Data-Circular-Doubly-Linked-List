import time
import os

class Node:
    def __init__(self, data):
        self.data = data
        self.next = None
        self.prev = None

class NewsTicker:
    def __init__(self):
        self.head = None
        self.size = 0

    def insert_news(self, data):
        new_node = Node(data)
        if not self.head:
            self.head = new_node
            new_node.next = self.head
            new_node.prev = self.head
        else:
            last = self.head.prev
            last.next = new_node
            new_node.prev = last
            new_node.next = self.head
            self.head.prev = new_node
        self.size += 1
        print("Berita berhasil ditambahkan!")

    def delete_news(self, pos):
        if not self.head or pos < 1 or pos > self.size:
            print("Posisi tidak valid atau list kosong.")
            return

        curr = self.head
        for _ in range(pos - 1):
            curr = curr.next
        
        if self.size == 1:
            self.head = None
        else:
            curr.prev.next = curr.next
            curr.next.prev = curr.prev
            if curr == self.head:
                self.head = curr.next
        
        self.size -= 1
        print(f"Berita '{curr.data}' berhasil dihapus.")

    def display_forward(self):
        if not self.head: return
        curr = self.head
        for _ in range(self.size):
            print(f"[BERITA HARI INI]: {curr.data}", end="\r")
            time.sleep(3)
            curr = curr.next
        print("\nSelesai.")

    def display_backward(self):
        if not self.head: return
        curr = self.head.prev
        for _ in range(self.size):
            print(f"[BERITA LALU]: {curr.data}", end="\r")
            time.sleep(3)
            curr = curr.prev
        print("\nSelesai.")

    def display_specific(self, pos):
        if not self.head or pos < 1 or pos > self.size:
            print("Berita tidak ditemukan.")
            return
        curr = self.head
        for _ in range(pos - 1):
            curr = curr.next
        print(f"Berita ke-{pos}: {curr.data}")

# Menu Utama
ticker = NewsTicker()
while True:
    print("MENU:")
    print("1. Insert")
    print("2. Delete")
    print("3. Forward")
    print("4. Backward")
    print("5. Exit")
    pilih = input ("Pilih menu (1-5): ")

    if pilih == '1':
        txt = input("Masukkan teks berita: ")
        ticker.insert_news(txt)
    elif pilih == '2':
        pos = int(input("Nomor urut berita yang dihapus: "))
        ticker.delete_news(pos)
    elif pilih == '3':
        ticker.display_forward()
    elif pilih == '4':
        ticker.display_backward()
    elif pilih == '5':
        break