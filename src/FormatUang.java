public class FormatUang {
    public static String rupiah(int angka) {
        return String.format("Rp%,d", angka).replace(',', '.');
    }
}