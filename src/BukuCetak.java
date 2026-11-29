public class BukuCetak extends Buku implements BisaDikirim {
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
    public int getBeratGram() {
        return beratGram;
    }

    @Override
    public int hitungHargaAkhir() {
        return getHarga() + hitungOngkir();
    }

    @Override
    public String getKeterangan() {
        return beratGram + " gram, ongkir " + FormatUang.rupiah(hitungOngkir());
    }
}