package UAP;
import java.util.ArrayList;

public class GoDriveRentalSystem{
    private ArrayList<Kendaraan> armada;

    public GoDriveRentalSystem(){
        armada = new ArrayList<>();
    }

    public void tambahKendaraan(Kendaraan k){
        armada.add(k);
        System.out.println("|INFO| Kendaraan berhasil ditambahkan : " + k.getNama() + " (" + k.getKode() + ")");
    }

    public void tampilkanArmada(){
        if (armada.isEmpty()){
            System.out.println("Belum ada kendaraan dalam armada");
            return;
        } 
        System.out.println("\n=== DAFTAR ARMADA GODRIVE ===");
        int no = 1;
        for (Kendaraan k : armada) {
            System.out.println(no + ". " + k.getInfo());
            no++;
        }
    }

    public void sewaKendaraan(String kode, int lamaSewa, boolean isVIP)throws Elsee{
        Kendaraan target = cariKendaraan(kode);
        if (target == null || !target.isTersedia()){
            throw new Elsee(kode);
        }

        target.setTersedia(false);
        double biayaDasar = (long) lamaSewa * target.getHargaSewa();
        double totalBiaya = target.hitungBiaya(lamaSewa);

        System.out.println("\n===TRANSAKSI SEWA GO DRIVE");
        System.out.println("Kendaraan berhasil disewa!");
        System.out.printf("Unit               : %s (%s)%n", target.getNama(), target.getKode());
        System.out.printf("Lama Sewa          : %d hari%n", lamaSewa);
        System.out.printf("Biaya Dasar Harian : Rp %,.0f%n", biayaDasar);

        if (target instanceof Mobil) {
            Mobil m = (Mobil) target;
            if (m.getJumlahKursi() > 5) {
                System.out.printf("Tambahan Kursi (>5) : Rp 50.000%n");
            }
        } else if(target instanceof Motor) {
            Motor mt = (Motor) target;
            if (mt.getJenisTransmisi().equalsIgnoreCase("Matik") ) {
                double asuransi = 10000 * lamaSewa;
                System.out.printf("Biaya Asuransi (Matik) : Rp %,.0f%n", asuransi);
            }
        }

        if (lamaSewa > 7){
            double diskon = totalBiaya * 0.05;
            totalBiaya -= diskon;
            System.out.printf("Diskon sewa >7 hari (5%%) : -Rp %,.0f%n", diskon);
        }

        if (isVIP){
            double diskonVIP = totalBiaya * 0.10;
            totalBiaya -= diskonVIP;
            System.out.printf("Diskon Member VIP (10%%) : -Rp %,.0f%n", diskonVIP);
        }

        System.out.println("-------------------------------");
        System.out.printf("TOTAL BIAYA AKHIR : Rp %,.0f%n", totalBiaya);
    }

    private Kendaraan cariKendaraan(String kode){
        for (Kendaraan k : armada){
            if(k.getKode().equalsIgnoreCase(kode)){
                return k;
            }
        }
        return null;
    }

    public void kembalikanKendaraan(String kode) {
        Kendaraan target = cariKendaraan(kode);
        if (target == null) {
            System.out.println("|ERROR| kendaraan dengan kode " + kode + " tidak ditemukan");
            return;
        }
        target.setTersedia(true);
        System.out.println("|INFO| Kendaraan " + target.getNama() + " (" + kode + ") berhasil dikembalikan. Status : Tersedia");
    }
}
