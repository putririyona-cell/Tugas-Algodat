// Node untuk linked list
class ListNode {
    Object data;
    ListNode next;

    ListNode(Object data) {
        this.data = data;
    }
}

// Iterator sederhana pengganti LinkedListItr
class LinkedListItr {
    private ListNode head, tail, current;

    public void first()      { current = head; }
    public boolean isInList(){ return current != null; }
    public boolean isLast()  { return current != null && current.next == null; }
    public void advance()    { if (current != null) current = current.next; }
    public Object retrieve() { return (current == null) ? null : current.data; }

    public void append(Object x) {
        ListNode n = new ListNode(x);
        if (head == null) {
            head = tail = current = n;
        } else {
            tail.next = n;
            tail = n;
        }
    }
}

// Daftar berindeks yang mengingat posisi terakhir (cursor)
class IndexedList {
    private LinkedListItr list;
    private int cursor = 0;

    public IndexedList() {
        list = new LinkedListItr();
    }

    public void add(Object x) {
        list.append(x);
    }

    // Menghitung jumlah elemen, lalu mengembalikan cursor ke awal
    public int size() {
        int total = 0;
        for (list.first(); list.isInList(); list.advance()) {
            total++;
        }
        list.first();
        cursor = 0;
        return total;
    }

    // Pindah ke indeks i; mulai dari awal hanya jika i berada sebelum cursor
    private boolean moveTo(int i) {
        if (i < 0) return false;
        if (cursor > i) {
            list.first();
            cursor = 0;
        }
        while (cursor < i && list.isInList()) {
            list.advance();
            cursor++;
        }
        return list.isInList();
    }

    // Mengambil elemen pada indeks i
    public Object get(int i) {
        if (moveTo(i)) {
            return list.retrieve();
        }
        return null;
    }

    // Maju satu langkah jika belum di elemen terakhir
    public void next() {
        if (!list.isLast()) {
            list.advance();
            cursor++;
        }
    }

    public static void main(String[] args) {
        IndexedList data = new IndexedList();
        data.add("Budi");
        data.add("Sari");
        data.add("Andi");
        data.add("Dewi");

        System.out.println("Ukuran   : " + data.size());
        System.out.println("Indeks 2 : " + data.get(2));
        System.out.println("Indeks 1 : " + data.get(1));
        System.out.println("Indeks 9 : " + data.get(9));
    }
}