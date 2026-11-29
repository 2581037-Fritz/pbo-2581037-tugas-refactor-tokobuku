public class BukuCetak extends Buku {
    private final int beratGram;

    public BukuCetak(String judul, String penulis, int harga, int beratGram) {
        super(judul, penulis, harga);
        this.beratGram = beratGram;
    }

    public int hitungOngkir() {
        int kelipatan = (beratGram + 499) / 500;
        return kelipatan * 5000;
    }

    @Override
    public int hitungHargaAkhir() {
        return getHarga() + hitungOngkir();
    }

    @Override
    public String getKeterangan() {
        return beratGram + " gram, ongkir " + FormatUang.rupiah(hitungOngkir());
    }

    @Override
    public int getBeratGram() {
        return beratGram;
    }

    @Override
    public String linkUnduh() {
        throw new UnsupportedOperationException(getJudul() + " tidak bisa diunduh");
    }

    @Override
    public int getDurasiMenit() {
        throw new UnsupportedOperationException(getJudul() + " bukan buku audio");
    }
}