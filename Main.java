package UAP;
import java.util.Scanner;

public class Main {
    static Scanner uap = new Scanner(System.in);
    static GoDriveRentalSystem sistem = new GoDriveRentalSystem();

    public static void main (String[] args){
        int pilihan;
        do {
            tampilkanMenu();
            System.out.println("Pilih Menu : "); 
            pilihan = uap.nextInt();
            uap.nextLine();
            
        switch (pilihan) {
            case 1 : 
                menuTambahKendaraan();
                break;
            case 2 :
                sistem.tampilkanArmada();
                break;
            case 3 : 
                menuSewa();
                break;
            case 4 : 
                menuKembalikan();
                break;
            case 5 : 
                System.out.println("Terimakasih telah Menggunakan Go Drive!");
                break;
            default :
                System.out.println("|ERROR| Pilihan tidak valid! Silahkan pilih kembali.");

            }

        } while (pilihan != 5);
    }

    static void tampilkanMenu(){
        System.out.println("\n=== GO DRIVE RENTAL SYSTEM ===");
        System.out.println("1. Tambah Kendaraan");
        System.out.println("2. Tampilkan Daftar Armada");
        System.out.println("3. Sewa Kendaraan");
        System.out.println("4. Kembalikan kendaraan");
        System.out.println("5. Keluar");
    }

    static void menuTambahKendaraan(){
        System.out.println("Masukkan Jenis Kendaraan (Mobil / Motor) : ");
        String jenis = uap.nextLine().trim().toLowerCase();

        System.out.println("Masukkan Kode Kendaraan : ");
        String kode = uap.nextLine().trim().toUpperCase();

        System.out.println("Masukkan Nama Kendaraan : ");
        String nama = uap.nextLine().trim();

        System.out.println("Masukkan Harga Sewa per Hari : ");
        double harga = uap.nextDouble();
        uap.nextLine();

        if (jenis.equals("mobil")) {
            System.out.println("Masukkan Kapasitas Kursi : ");
            int kursi = uap.nextInt();
            uap.nextLine();
            sistem.tambahKendaraan(new Mobil(kode, nama, harga, kursi));
        } else if (jenis.equals("motor")){
            System.out.println("Masukkan jenis Transmisi (Manual / Matik) : ");
            String transmisi = uap.nextLine().trim();
            sistem.tambahKendaraan(new Motor(kode, nama, harga, transmisi ));
        } else {
            System.out.println("|ERROR| Jenis Kendaraan tidak dikenali!");
        }
    }

    static void menuSewa(){
        System.out.print("Masukkan Kode Kendaraan yang ingin disewa : ");
        String kode = uap.nextLine().trim().toUpperCase();

        System.out.println("Masukkan durasi sewa (dalam hari) : ");
        int durasi = uap.nextInt();
        uap.nextLine();

        System.out.println("Apakah Anda Member VIP? (y/n) : ");
        String vipInput = uap.nextLine().trim().toLowerCase();
        boolean isVIP = vipInput.equals("y");

        try {
            sistem.sewaKendaraan(kode, durasi, isVIP);
        } catch (Elsee e) {
            throw new RuntimeException(e);
        }
    }

    static void menuKembalikan(){
        System.out.println("Masukkan Kode kendaraan yang ingin dikembalikan : ");
        String kode = uap.nextLine().trim().toUpperCase();
        sistem.kembalikanKendaraan(kode);
    }
}