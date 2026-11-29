public class StrukPrinter {
    public void cetakStruk(String pelanggan, Keranjang keranjang, MetodeBayar metodeBayar,
                           int totalBelanja, int totalBayar) {
        System.out.println("================ STRUK =================");
        System.out.println("Pelanggan : " + pelanggan);
        for (Buku b : keranjang.getDaftarBuku()) {
            System.out.println(b.getJudul() + " (" + b.getPenulis() + ")");
            System.out.println("  Harga       : " + FormatUang.rupiah(b.getHarga()));
            System.out.println("  Keterangan  : " + b.getKeterangan());
            System.out.println("  Harga akhir : " + FormatUang.rupiah(b.hitungHargaAkhir()));
        }
        System.out.println("-----------------------------------------");
        System.out.println("Total belanja : " + FormatUang.rupiah(totalBelanja));
        System.out.println("Metode bayar  : " + metodeBayar.getNama());
        System.out.println("Total bayar   : " + FormatUang.rupiah(totalBayar));

        int totalBerat = 0;
        for (BukuCetak b : keranjang.getDaftarCetak()) {
            totalBerat += b.getBeratGram();
        }
        System.out.println("Berat kiriman : " + totalBerat + " gram");

        System.out.println("-------------- LINK UNDUH ---------------");
        for (String link : keranjang.getDaftarLinkUnduh()) {
            System.out.println(link);
        }
        System.out.println("-----------------------------------------");
    }
}