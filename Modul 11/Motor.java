public class Motor extends Kendaraan {

    private String jenisTransmisi;

    public Motor(String kode, String nama, double hargaSewa, String jenisTransmisi) {
        super(kode, nama, hargaSewa);
        this.jenisTransmisi = jenisTransmisi;
    }

    public String getJenisTransmisi() {
        return jenisTransmisi;
    }

    @Override
    public double hitungBiaya(int lamaSewa) {
        double total = lamaSewa * getHargaSewa();

        if (jenisTransmisi.equalsIgnoreCase("matik")) {
            total += (10000 * lamaSewa);
        }
        return total;
    }

    @Override
    public void tampilInfo() {
        System.out.printf(
            "[MOTOR] Kode: %4s | Nama: %-18s | Transmisi: %-6s | Tarif: Rp%,.0f/hari | Status: %s\n",
            getKode(),
            getNama(),
            jenisTransmisi,
            getHargaSewa(),
            (isTersedia() ? "Tersedia" : "Disewa")
        );
    }
}