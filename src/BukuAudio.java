public class BukuAudio extends Buku {
    private final int durasiMenit;

    public BukuAudio(String judul, String penulis, int harga, int durasiMenit) {
        super(judul, penulis, harga);
        this.durasiMenit = durasiMenit;
    }

    @Override
    public int hitungHargaAkhir() {
        return getHarga() * 90 / 100;
    }

    @Override
    public String getKeterangan() {
        return durasiMenit + " menit, diskon 10%";
    }

    @Override
    public int getBeratGram() {
        throw new UnsupportedOperationException(getJudul() + " tidak punya berat");
    }

    @Override
    public String linkUnduh() {
        String slug = getJudul().toLowerCase().replace(' ', '-');
        return "https://toko.buku/audio/" + slug;
    }

    @Override
    public int getDurasiMenit() {
        return durasiMenit;
    }
}