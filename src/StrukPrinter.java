public class StrukPrinter {
    public void cetakStruk(String pelanggan, Keranjang keranjang, String namaMetode,
                           int totalBelanja, int totalBayar, Toko toko) {
        System.out.println("================ STRUK =================");
        System.out.println("Pelanggan : " + pelanggan);
        for (Buku b : keranjang.getDaftarBuku()) {
            System.out.println(b.getJudul() + " (" + b.getPenulis() + ")");
            System.out.println("  Harga       : " + FormatUang.rupiah(b.getHarga()));
            System.out.println("  Keterangan  : " + toko.keterangan(b));
            System.out.println("  Harga akhir : " + FormatUang.rupiah(toko.hargaAkhir(b)));
        }
        System.out.println("-----------------------------------------");
        System.out.println("Total belanja : " + FormatUang.rupiah(totalBelanja));
        System.out.println("Metode bayar  : " + namaMetode);
        System.out.println("Total bayar   : " + FormatUang.rupiah(totalBayar));

        int totalBerat = 0;
        for (Buku b : keranjang.getDaftarBuku()) {
            if (b.jenis.equals("CETAK")) {
                totalBerat += b.getBeratGram();
            }
        }
        System.out.println("Berat kiriman : " + totalBerat + " gram");

        System.out.println("-------------- LINK UNDUH ---------------");
        for (Buku b : keranjang.getDaftarBuku()) {
            if (!b.jenis.equals("CETAK")) {
                System.out.println(b.linkUnduh());
            }
        }
        System.out.println("-----------------------------------------");
    }
}