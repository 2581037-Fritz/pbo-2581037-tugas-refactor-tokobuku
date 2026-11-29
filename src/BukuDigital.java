public class BukuDigital extends Buku {
    private final double ukuranMB;

    public BukuDigital(String judul, String penulis, int harga, double ukuranMB) {
        super(judul, penulis, harga);
        this.ukuranMB = ukuranMB;
    }

    @Override
    public int hitungHargaAkhir() {
        return getHarga() * 80 / 100;
    }

    @Override
    public String getKeterangan() {
        return ukuranMB + " MB, diskon 20%";
    }

    @Override
    public int getBeratGram() {
        throw new UnsupportedOperationException(getJudul() + " tidak punya berat");
    }

    @Override
    public String linkUnduh() {
        String slug = getJudul().toLowerCase().replace(' ', '-');
        return "https://toko.buku/ebook/" + slug;
    }

    @Override
    public int getDurasiMenit() {
        throw new UnsupportedOperationException(getJudul() + " bukan buku audio");
    }
}