import java.util.ArrayList;
import java.util.List;

public class Keranjang {
    private final List<Buku> daftarBuku = new ArrayList<>();
    private final List<BukuCetak> daftarCetak = new ArrayList<>();
    private final List<String> daftarLinkUnduh = new ArrayList<>();

    public void tambah(BukuCetak buku) {
        daftarBuku.add(buku);
        daftarCetak.add(buku);
    }

    public void tambah(BukuDigital buku) {
        daftarBuku.add(buku);
        daftarLinkUnduh.add(buku.linkUnduh());
    }

    public void tambah(BukuAudio buku) {
        daftarBuku.add(buku);
        daftarLinkUnduh.add(buku.linkUnduh());
    }

    public List<Buku> getDaftarBuku() {
        return daftarBuku;
    }

    public List<BukuCetak> getDaftarCetak() {
        return daftarCetak;
    }

    public List<String> getDaftarLinkUnduh() {
        return daftarLinkUnduh;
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