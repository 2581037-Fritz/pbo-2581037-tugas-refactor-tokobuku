public class Toko {
    Keranjang keranjang = new Keranjang();
    EmailSender email = new EmailSender();
    FileRiwayat riwayat = new FileRiwayat();
    StrukPrinter printer = new StrukPrinter();

    public void tambah(Buku buku) {
        keranjang.tambah(buku);
    }

    int hitungOngkir(Buku b) {
        int kelipatan = (b.getBeratGram() + 499) / 500;
        return kelipatan * 5000;
    }

    int hargaAkhir(Buku b) {
        switch (b.jenis) {
            case "CETAK":
                return b.getHarga() + hitungOngkir(b);
            case "DIGITAL":
                return b.getHarga() * 80 / 100;
            case "AUDIO":
                return b.getHarga() * 90 / 100;
            default:
                return b.getHarga();
        }
    }

    String keterangan(Buku b) {
        switch (b.jenis) {
            case "CETAK":
                return b.getBeratGram() + " gram, ongkir " + FormatUang.rupiah(hitungOngkir(b));
            case "DIGITAL":
                return b.ukuranMB + " MB, diskon 20%";
            case "AUDIO":
                return b.getDurasiMenit() + " menit, diskon 10%";
            default:
                return "-";
        }
    }

    String namaMetode(String metode) {
        if (metode.equals("TUNAI")) {
            return "Tunai";
        } else if (metode.equals("TRANSFER")) {
            return "Transfer (+Rp2.500)";
        } else if (metode.equals("EWALLET")) {
            return "E-Wallet (diskon 2%)";
        }
        return "?";
    }

    int totalBayar(String metode, int totalBelanja) {
        if (metode.equals("TUNAI")) {
            return totalBelanja;
        } else if (metode.equals("TRANSFER")) {
            return totalBelanja + 2500;
        } else if (metode.equals("EWALLET")) {
            return totalBelanja * 98 / 100;
        }
        return totalBelanja;
    }

    public void checkout(String pelanggan, String alamatEmail, String metode) {
        int total = 0;
        for (Buku b : keranjang.getDaftarBuku()) {
            total += hargaAkhir(b);
        }
        int bayar = totalBayar(metode, total);

        printer.cetakStruk(pelanggan, keranjang, namaMetode(metode), total, bayar, this);
        riwayat.simpan(pelanggan + ";" + keranjang.jumlahBuku() + " buku;" + FormatUang.rupiah(bayar));
        email.kirim(alamatEmail, "Terima kasih " + pelanggan + ", total bayar " + FormatUang.rupiah(bayar));
    }
}