import java.util.ArrayList;
import java.util.List;

public class Keranjang {
    private final List<Buku> daftarBuku = new ArrayList<>();
    private final List<BisaDikirim> daftarDikirim = new ArrayList<>();
    private final List<BisaDiunduh> daftarDiunduh = new ArrayList<>();

    public void tambah(BukuCetak buku) {
        daftarBuku.add(buku);
        daftarDikirim.add(buku);
    }

    public void tambah(BukuDigital buku) {
        daftarBuku.add(buku);
        daftarDiunduh.add(buku);
    }

    public void tambah(BukuAudio buku) {
        daftarBuku.add(buku);
        daftarDiunduh.add(buku);
    }

    public List<Buku> getDaftarBuku() {
        return daftarBuku;
    }

    public List<BisaDikirim> getDaftarDikirim() {
        return daftarDikirim;
    }

    public List<BisaDiunduh> getDaftarDiunduh() {
        return daftarDiunduh;
    }

    public int hitungTotalBelanja() {
        int total = 0;
        for (Buku b : daftarBuku) {
            total += b.hitungHargaAkhir();
        }
        return total;
    }

    public int jumlahBuku() {
        return daftarBuku.size();
    }
}