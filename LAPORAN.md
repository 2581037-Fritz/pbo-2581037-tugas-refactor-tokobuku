# Laporan Refactoring Toko Buku (SOLID)

## 1. Single Responsibility Principle (SRP)
**a. Kutipan kode awal yang melanggar:**
```java
class Toko {
    ArrayList<Buku> keranjang = new ArrayList<>();
    EmailSender email = new EmailSender();
    FileRiwayat riwayat = new FileRiwayat();
    ...
    void checkout(String pelanggan, String alamatEmail, String metode) {
        System.out.println("================ STRUK =================");
        ...
        riwayat.simpan(...);
        email.kirim(...);
    }
    String formatRupiah(int angka) { ... }
}
```
**b. Penjelasan masalah:**
Class `Toko` memikul terlalu banyak tanggung jawab sekaligus, mulai dari menyimpan item belanja, menghitung ongkir dan diskon, memformat mata uang, mencetak struk ke konsol, menyimpan riwayat transaksi, hingga mengirim email notifikasi. Jika format struk atau aturan penulisan mata uang berubah, class `Toko` harus ikut dimodifikasi.

**c. Hasil refactor:**
Tanggung jawab dipecah menjadi `Keranjang` (mengelola daftar buku dan menghitung total belanja), `StrukPrinter` (mencetak rincian struk ke konsol), `FormatUang` (memformat angka ke Rupiah), serta `Toko` yang kini fokus mengoordinasikan alur checkout.

---

## 2. Open/Closed Principle (OCP)
**a. Kutipan kode awal yang melanggar:**
```java
int hargaAkhir(Buku b) {
    switch (b.jenis) {
        case "CETAK":
            return b.getHarga() + hitungOngkir(b);
        case "DIGITAL":
            return b.getHarga() * 80 / 100;
        case "AUDIO":
            return b.getHarga() * 90 / 100;
        ...
    }
}

int totalBayar(String metode, int totalBelanja) {
    if (metode.equals("TUNAI")) { ... }
    else if (metode.equals("TRANSFER")) { ... }
    else if (metode.equals("EWALLET")) { ... }
}
```
**b. Penjelasan masalah:**
Perhitungan harga akhir, keterangan buku, serta biaya atau diskon metode pembayaran bergantung pada percabangan `switch` dan `if-else` berbasis string. Setiap penambahan jenis buku baru maupun metode pembayaran baru memaksa kita memodifikasi kode lama yang sudah berjalan.

**c. Hasil refactor:**
`Buku` diubah menjadi abstract class dengan turunan `BukuCetak`, `BukuDigital`, dan `BukuAudio` yang masing-masing menghitung harga akhir dan keterangannya sendiri. Metode pembayaran diekstrak menjadi interface `MetodeBayar` dengan implementasi `Tunai`, `Transfer`, dan `EWallet`.

---

## 3. Liskov Substitution Principle (LSP)
**a. Kutipan kode awal yang melanggar:**
```java
public int getBeratGram() {
    if (!jenis.equals("CETAK")) {
        throw new UnsupportedOperationException(judul + " tidak punya berat");
    }
    return beratGram;
}
```
**b. Penjelasan masalah:**
Method `getBeratGram()`, `linkUnduh()`, dan `getDurasiMenit()` dipaksakan ada pada semua objek `Buku`, lalu melempar `UnsupportedOperationException` saat dipanggil pada jenis buku yang tidak sesuai. Hal ini melanggar LSP karena objek turunan `Buku` tidak dapat menggantikan induknya secara konsisten tanpa risiko error saat runtime.

**c. Hasil refactor:**
Menghapus seluruh `UnsupportedOperationException` dan method spesifik tipe dari `Produk` serta `Buku`. Kontrak `Buku` kini hanya memuat operasi yang pasti dimiliki semua buku (`getJudul()`, `getPenulis()`, `getHarga()`, `hitungHargaAkhir()`, dan `getKeterangan()`).

---

## 4. Interface Segregation Principle (ISP)
**a. Kutipan kode awal yang melanggar:**
```java
interface Produk {
    String getJudul();
    String getPenulis();
    int getHarga();
    int getBeratGram();      // hanya masuk akal untuk buku cetak
    String linkUnduh();      // hanya masuk akal untuk buku digital & audio
    int getDurasiMenit();    // hanya masuk akal untuk buku audio
}
```
**b. Penjelasan masalah:**
Interface `Produk` terlalu gemuk karena menggabungkan perilaku fisik (berat pengiriman) dan perilaku digital (link unduh serta durasi) dalam satu kontrak. Akibatnya, class buku dipaksa bergantung pada method yang tidak relevan dengan karakteristiknya.

**c. Hasil refactor:**
Memisahkan kapabilitas khusus ke dalam dua role interface kecil, yaitu `BisaDikirim` (`getBeratGram()`) yang hanya diimplementasikan oleh `BukuCetak`, dan `BisaDiunduh` (`linkUnduh()`) yang hanya diimplementasikan oleh `BukuDigital` dan `BukuAudio`.

---

## 5. Dependency Inversion Principle (DIP)
**a. Kutipan kode awal yang melanggar:**
```java
class Toko {
    ArrayList<Buku> keranjang = new ArrayList<>();
    EmailSender email = new EmailSender();
    FileRiwayat riwayat = new FileRiwayat();
```
**b. Penjelasan masalah:**
Modul tingkat tinggi `Toko` bergantung langsung pada implementasi konkret tingkat rendah (`EmailSender` dan `FileRiwayat`) dengan membuat objeknya sendiri menggunakan `new`. Jika ke depan riwayat ingin disimpan ke database atau notifikasi dikirim lewat saluran lain, class `Toko` harus ikut diubah.

**c. Hasil refactor:**
Membuat interface `PenyimpanRiwayat` (diimplementasikan oleh `FileRiwayat`) dan `PengirimNotifikasi` (diimplementasikan oleh `EmailSender`). `Toko` menerima dependensi tersebut melalui constructor bertipe interface (*Constructor Injection*), sementara `TokoBukuSolid.main` menjadi satu-satunya tempat yang menyusun objek dengan `new`.

---

## Bagian yang Tidak Perlu Abstraksi (YAGNI / KISS)
Bagian yang sengaja tidak diberi interface atau abstraksi tambahan adalah `FormatUang` serta `StrukPrinter`. `FormatUang` hanya berisi satu fungsi utilitas statis sederhana untuk memformat angka ke Rupiah tanpa variasi perilaku, sehingga membuat interface seperti `CurrencyFormatter` hanya akan menambah kerumitan yang belum dibutuhkan (*You Aren't Gonna Need It* / YAGNI). Begitu pula `StrukPrinter` tetap dibuat sebagai class konkret langsung karena saat ini hanya ada satu format pencetakan struk ke konsol, sehingga menjaga struktur kode tetap ringkas dan mudah dipahami (*Keep It Simple, Stupid* / KISS).