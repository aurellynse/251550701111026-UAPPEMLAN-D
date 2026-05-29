import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) 
    {
        GoDriveRentalSystem system = new GoDriveRentalSystem();

        // data awal
        system.tambahKendaraan(
            new Mobil("MBL01",
            "Toyota Avanza",
            350000,
            7)
        );

        system.tambahKendaraan(
            new Mobil("MBL02",
            "Daihatsu Sigra",
            300000,
            7)
        );

        system.tambahKendaraan(
            new Mobil("MBL03",
            "Honda Brio",
            280000,
            5)
        );

        system.tambahKendaraan(
            new Motor("MTR01",
            "Honda Vario",
            80000,
            "Matik")
        );

        system.tambahKendaraan(
            new Motor("MTR02",
            "Yamaha NMAX",
            100000,
            "Matik")
        );

        int pilih;

        do 
        {
            System.out.println("\n======== MENU GO DRIVE RENTAL SYSTEM ========");

            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Tampilkan Daftar Kendaraan");
            System.out.println("3. Sewa Kendaraan");
            System.out.println("4. Kembalikan Kendaraan");
            System.out.println("5. Keluar");

            System.out.print("Pilih menu: ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) 
            {
                case 1:
                    tambahKendaraan(system);
                    break;

                case 2:
                    system.tampilkanDaftarKendaraan();
                    break;

                case 3:
                    menuSewa(system);
                    break;

                case 4:
                    menuKembali(system);
                    break;

                case 5:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Menu tidak valid.");
            }
        } while (pilih != 5);
    }

    public static void tambahKendaraan(GoDriveRentalSystem system) 
    {
        System.out.print("Masukkan jenis kendaraan (mobil/motor): ");

        String jenis = input.nextLine();
        System.out.print("Masukkan kode kendaraan: ");
        String kode = input.nextLine();
        System.out.print("Masukkan nama kendaraan: ");
        String nama = input.nextLine();
        System.out.print("Masukkan harga sewa per hari: ");

        double harga = input.nextDouble();
        input.nextLine();

        //nanya sesuai jenis kendaraaan
        if (jenis.equalsIgnoreCase("mobil")) 
        {
            System.out.print("Masukkan kapasitas kursi: ");
            int kursi = input.nextInt();
            input.nextLine();
            system.tambahKendaraan(new Mobil(kode, nama, harga, kursi));

        } 
        else if (jenis.equalsIgnoreCase("motor")) 
        {
            System.out.print("Masukkan jenis transmisi: ");
            String transmisi = input.nextLine();
            system.tambahKendaraan(new Motor(kode, nama, harga, transmisi));
        }
    }

    public static void menuSewa(GoDriveRentalSystem system) 
    {
        try 
        {
            System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
            String kode = input.nextLine();
            System.out.print("Masukkan durasi sewa (dalam hari): ");
            int lama = input.nextInt();
            input.nextLine();
            System.out.print("Apakah Anda Member VIP? (y/n): ");
            char vipInput = input.next().charAt(0);

            boolean vip = (vipInput == 'y' || vipInput == 'Y');
            system.sewaKendaraan(kode, lama, vip);
        } 
        catch (KendaraanTidakTersediaException e) 
        {
            System.out.println("\nException in thread \"main\" "+ e);
        }
    }

    public static void menuKembali(GoDriveRentalSystem system) 
    {
        System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
        String kode = input.nextLine();
        system.kembalikanKendaraan(kode);
    }
}