package UAP;
public class Mobil extends Kendaraan {
    private int jumlahKursi;

    public Mobil(String kode, String nama, double hargaSewa, int jumlahKursi){
        super(kode, nama, hargaSewa, true);
        this.jumlahKursi = jumlahKursi;
    }

    public int getJumlahKursi(){
        return jumlahKursi;
    }

    @Override
    public double hitungBiaya(int lamaSewa) {
        double total = lamaSewa * getHargaSewa();
        if (jumlahKursi > 4) {
            total += 50000;
        }
        return total;
    }

    @Override 
    public String getInfo(){
        String status = isTersedia() ? "Tersedia" : "Tidak Tersedia";
        return "[MOBIL] kode : " + getKode() +  " | Nama : " + getNama() + " | Kursi : " + getJumlahKursi() + " | Tarif : Rp. " + String.format("%,.0f", getHargaSewa()) + "/hari" + " | Status : " + status;
    }
}