public class Mobil extends Kendaraan {

    private int jumlahKursi;

    public Mobil(String kode, String nama, double hargaSewa, int jumlahKursi) {
        super(kode, nama, hargaSewa);
        this.jumlahKursi = jumlahKursi;
    }

    public int getJumlahKursi() {
        return jumlahKursi;
    }

    @Override
    public double hitungBiaya(int lamaSewa) {

        double total = lamaSewa * getHargaSewa();

        if (jumlahKursi > 5) {
            total += 50000;
        }
        return total;
    }

    @Override
    public void tampilInfo() {
        System.out.printf(
            "[MOBIL] Kode: %-4s | Nama: %-18s | Kursi: %d | Tarif: Rp%,.0f/hari | Status: %s\n",
            getKode(),
            getNama(),
            jumlahKursi,
            getHargaSewa(),
            (isTersedia() ? "Tersedia" : "Disewa")
        );
    }
}
