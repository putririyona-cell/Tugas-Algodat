class Siswa {
    String nama;
    int nilai;

    Siswa(String nama, int nilai) { //konstruktor
        this.nama = nama;
        this.nilai = nilai;
    }
}

class RankNode { // node untuk linked list
    Siswa data;
    RankNode next;

    RankNode(Siswa data, RankNode next) {
        this.data = data;
        this.next = next;
    }
}

class RankKelas { // untuk menyimpan data siswa
    private RankNode sentinel; // dummy node untuk mempermudah operasi
    private RankNode cursor; // pointer untuk iterasi
    private int jumlah;

    public RankKelas() {
        sentinel = new RankNode(null, null);
        sentinel.next = sentinel;
        cursor = sentinel;
        jumlah = 0;
    }

    public void tambah(String nama, int nilai) { // untuk menambah daftar siswa
        Siswa baru = new Siswa(nama, nilai);
        RankNode prev = sentinel;
        while (prev.next != sentinel && prev.next.data.nilai >= nilai) {
            prev = prev.next;
        }
        prev.next = new RankNode(baru, prev.next);
        jumlah++;
    }

    public boolean hapus(String nama) { // untuk mengahapus
        RankNode prev = sentinel;
        while (prev.next != sentinel) {
            if (prev.next.data.nama.equalsIgnoreCase(nama)) {
                prev.next = prev.next.next;
                jumlah--;
                return true;
            }
            prev = prev.next;
        }
        return false;
    }

    public void moveToStart() { // untuk mengatur posisi siswa
        cursor = sentinel.next;
        if (cursor == sentinel) cursor = null;
    }

    public boolean isAtEnd() { // uuntuk mengecek posisi siswa terakhir 
        return cursor != null && cursor.next == sentinel;
    }

    public void moveNext() { // untuk mengatur posisi selanjutnya
        if (cursor != null) {
            cursor = cursor.next;
            if (cursor == sentinel) cursor = null;
        }
    }

    public Siswa getCurrent() { // untuk mendapatkan data siswa
        return (cursor == null) ? null : cursor.data;
    }

    public void cetakRanking() { // menampilkan daftar siswa serta rankingnya
        System.out.println("=== RANKING KELAS ===");
        System.out.printf("%-6s %-12s %s%n", "Rank", "Nama", "Nilai");

        int posisi = 0;
        int rank = 0;
        int nilaiSebelumnya = -1;

        moveToStart();
        while (getCurrent() != null) {
            posisi++;
            Siswa s = getCurrent();
            if (s.nilai != nilaiSebelumnya) {
                rank = posisi;
                nilaiSebelumnya = s.nilai;
            }
            System.out.printf("%-6d %-12s %d%s%n", rank, s.nama, s.nilai,
                    isAtEnd() ? "   <- terakhir" : "");
            moveNext();
        }
        System.out.println("Total siswa: " + jumlah);
    }

    public Siswa juara() {
        return (sentinel.next == sentinel) ? null : sentinel.next.data;
    }
}

public class RankKelasDemo {
    public static void main(String[] args) {
        RankKelas kelas = new RankKelas();

        kelas.tambah("Budi", 85);
        kelas.tambah("Ani", 92);
        kelas.tambah("Citra", 78);
        kelas.tambah("Dedi", 92);
        kelas.tambah("Eka", 88);

        kelas.cetakRanking();

        System.out.println();
        System.out.println("Juara kelas: " + kelas.juara().nama);

        kelas.hapus("Budi");
        System.out.println();
        kelas.cetakRanking();
    }
}
