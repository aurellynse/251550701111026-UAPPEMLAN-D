import java.util.ArrayList;

public class GoDriveRentalSystem {

    private ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();

    public void tambahKendaraan(Kendaraan k) {
        daftarKendaraan.add(k);
        System.out.println("[INFO] Kendaraan berhasil ditambahkan: " + k.getNama() + " (" + k.getKode() + ")");
    }

    public void tampilkanDaftarKendaraan() {
        System.out.println("\n======== DAFTAR KENDARAAN GODRIVE ========");
        int no = 1; //cuma buat counter disini aj

        for (Kendaraan k : daftarKendaraan) {
            System.out.print(no + ". ");
            k.tampilInfo();
            no++;
        }
    }

    public void sewaKendaraan(
    String kode,
    int lamaSewa,
    boolean vip)

    throws KendaraanTidakTersediaException 
    {
        for (Kendaraan k : daftarKendaraan) 
        {
            if (k.getKode().equalsIgnoreCase(kode)) 
            {
                if (!k.isTersedia()) 
                {
                    throw new KendaraanTidakTersediaException("Kendaraan dengan kode " + kode + " gagal disewa. Alasan: Kendaraan sedang disewa atau tidak ditemukan!");
                }
                k.setTersedia(false);
                double total = k.hitungBiaya(lamaSewa);
                double diskon = 0;

                // diskon VIP
                if (vip) {
                    diskon += total * 0.1;
                }

                // diskon >7 hari
                if (lamaSewa > 7) {
                    diskon += total * 0.05;
                }

                double totalAkhir = total - diskon;

                System.out.println("\n======== TRANSAKSI SEWA GODRIVE ========");
                System.out.println("Kendaraan Berhasil Disewa!");
                System.out.println("Unit                : " + k.getNama() + " (" + k.getKode() + ")");
                System.out.println("Lama Sewa           : " + lamaSewa + " hari");
                System.out.printf("Biaya Dasar         : Rp %,.0f\n", total);

                if (vip) {
                    System.out.printf("Diskon VIP (10%%)    : -Rp %,.0f\n", total * 0.1);
                }

                if (lamaSewa > 7) {
                    System.out.printf("Diskon >7 Hari (5%%) : -Rp %,.0f\n", total * 0.05);
                }

                System.out.println("------------------------------------");

                System.out.printf("TOTAL BIAYA AKHIR   : Rp %,.0f\n", totalAkhir);
                return;
            }
        }

        throw new KendaraanTidakTersediaException("Kendaraan dengan kode " + kode + " gagal disewa. Alasan: Kendaraan sedang disewa atau tidak ditemukan!");
    }

    public void kembalikanKendaraan(String kode) 
    {
        for (Kendaraan k : daftarKendaraan) 
        {
            if (k.getKode().equalsIgnoreCase(kode)) 
            {
                k.setTersedia(true);
                System.out.println("[INFO] Kendaraan " + k.getNama() + " (" + k.getKode() + ") berhasil dikembalikan. Status: Tersedia.");
                return;
            }
        }
        System.out.println("[ERROR] Kode kendaraan tidak ditemukan.");
    }
}