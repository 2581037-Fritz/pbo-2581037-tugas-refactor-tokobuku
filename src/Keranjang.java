import java.util.ArrayList;
import java.util.List;

public class Keranjang {
    private final List<Buku> daftarBuku = new ArrayList<>();

    public void tambah(Buku buku) {
        daftarBuku.add(buku);
    }

    public List<Buku> getDaftarBuku() {
        return daftarBuku;
    }

    public int jumlahBuku() {
        return daftarBuku.size();
    }
}