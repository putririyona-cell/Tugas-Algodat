// =====================================================
// Doubly Linked List - Riwayat Browser
// Gabungan slide "Doubly List Node" + "Doubly Linked-List"
// =====================================================

// ---------- Slide 1: Doubly List Node ----------
class PageNode {
    String url;      // element
    PageNode prev;
    PageNode next;

    // konstruktor 1: prev & next = null
    PageNode(String url) {
        this.url = url;
        this.next = null;
        this.prev = null;
    }

    // konstruktor 2: prev & next ditentukan langsung
    PageNode(String url, PageNode prev, PageNode next) {
        this.url = url;
        this.prev = prev;
        this.next = next;
    }
}

// ---------- Slide 2: Doubly Linked-List ----------
class BrowserHistory {
    private PageNode head = null;
    private PageNode tail = null;
    private PageNode current = null;

    public BrowserHistory() {
        tail = new PageNode("dummy tail", null, null);
        head = new PageNode("dummy head", null, tail);
        tail.prev = head;
        current = head;
    }

    // buka halaman baru setelah current; riwayat forward dibuang
    public void visit(String url) {
        PageNode baru = new PageNode(url, current, tail);
        current.next = baru;
        tail.prev = baru;
        current = baru;
    }

    public boolean canGoBack() {
        return current != head && current.prev != head;
    }

    public boolean canGoForward() {
        return current != head && current.next != tail;
    }

    // tombol Back
    public String back() {
        if (canGoBack()) current = current.prev;
        return getCurrentUrl();
    }

    // tombol Forward
    public String forward() {
        if (canGoForward()) current = current.next;
        return getCurrentUrl();
    }

    public String getCurrentUrl() {
        return (current == head) ? "(halaman kosong)" : current.url;
    }

    // hapus seluruh riwayat
    public void clear() {
        head.next = tail;
        tail.prev = head;
        current = head;
    }

    // cetak riwayat terlama -> terbaru, ">>" = halaman aktif
    public void cetakRiwayat() {
        System.out.println("--- Riwayat Browser ---");
        if (head.next == tail) {
            System.out.println("(kosong)");
            return;
        }
        PageNode p = head.next;
        int no = 1;
        while (p != tail) {
            System.out.println((p == current ? ">> " : "   ") + no + ". " + p.url);
            p = p.next;
            no++;
        }
    }
}

// ---------- Main ----------
public class BrowserHistoryDoubly {
    public static void main(String[] args) {
        BrowserHistory browser = new BrowserHistory();

        browser.visit("google.com");
        browser.visit("youtube.com");
        browser.visit("github.com");
        browser.visit("stackoverflow.com");
        browser.cetakRiwayat();

        System.out.println("\nTekan Back 2x");
        browser.back();
        System.out.println("Sekarang di: " + browser.back());
        browser.cetakRiwayat();

        System.out.println("\nTekan Forward 1x");
        System.out.println("Sekarang di: " + browser.forward());

        System.out.println("\nBuka halaman baru: wikipedia.org");
        browser.visit("wikipedia.org");
        browser.cetakRiwayat();
        System.out.println("Bisa Forward? " + browser.canGoForward());

        System.out.println("\nHapus riwayat");
        browser.clear();
        browser.cetakRiwayat();
    }
}