public class Toko {
    EmailSender email = new EmailSender();
    FileRiwayat riwayat = new FileRiwayat();
    StrukPrinter printer = new StrukPrinter();

    public void checkout(String pelanggan, String alamatEmail, Keranjang keranjang, MetodeBayar metode) {
        int total = keranjang.hitungTotalBelanja();
        int bayar = metode.hitungTotalBayar(total);

        printer.cetakStruk(pelanggan, keranjang, metode, total, bayar);
        riwayat.simpan(pelanggan + ";" + keranjang.jumlahBuku() + " buku;" + FormatUang.rupiah(bayar));
        email.kirim(alamatEmail, "Terima kasih " + pelanggan + ", total bayar " + FormatUang.rupiah(bayar));
    }
}