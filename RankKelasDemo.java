class Siswa {
    String nama;
    int nilai;

    Siswa(String nama, int nilai) {
        this.nama = nama;
        this.nilai = nilai;
    }
}

class RankNode {
    Siswa data;
    RankNode next;

    RankNode(Siswa data, RankNode next) {
        this.data = data;
        this.next = next;
    }
}

class RankKelas {
    private RankNode sentinel; // dummy head
    private RankNode cursor;
    private int jumlah;

    public RankKelas() {
        sentinel = new RankNode(null, null);
        sentinel.next = sentinel;
        cursor = sentinel;
        jumlah = 0;
    }

    // tambah siswa, otomatis terurut dari nilai tertinggi ke terendah
    public void tambah(String nama, int nilai) {
        Siswa baru = new Siswa(nama, nilai);
        RankNode prev = sentinel;
        while (prev.next != sentinel && prev.next.data.nilai >= nilai) {
            prev = prev.next;
        }
        prev.next = new RankNode(baru, prev.next);
        jumlah++;
    }

    // hapus siswa berdasarkan nama
    public boolean hapus(String nama) {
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

    public void moveToStart() {
        cursor = sentinel.next;
        if (cursor == sentinel) cursor = null;
    }

    public boolean isAtEnd() {
        return cursor != null && cursor.next == sentinel;
    }

    public void moveNext() {
        if (cursor != null) {
            cursor = cursor.next;
            if (cursor == sentinel) cursor = null;
        }
    }

    public Siswa getCurrent() {
        return (cursor == null) ? null : cursor.data;
    }

    // cetak ranking; nilai sama = rank sama (1, 2, 2, 4, ...)
    public void cetakRanking() {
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

    // siswa peringkat 1 (atau null jika kosong)
    public Siswa juara() {
        return (sentinel.next == sentinel) ? null : sentinel.next.data;
    }
}

public class RankKelasDemo {
    public static void main(String[] args) {
        RankKelas kelas = new RankKelas();

        kelas.tambah("Buna", 85);
        kelas.tambah("Aini", 92);
        kelas.tambah("Yuna", 78);
        kelas.tambah("Ian", 92);
        kelas.tambah("Jess", 88);

        kelas.cetakRanking();

        System.out.println();
        System.out.println("Juara kelas: " + kelas.juara().nama);

        kelas.hapus("Buna");
        System.out.println();
        kelas.cetakRanking();
    }
}