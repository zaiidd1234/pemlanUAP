package UAP;
public class Motor extends Kendaraan{

    private String jenisTransmisi;

    public Motor (String kode, String nama, double hargaSewa,String jenisTransmisi){
        super(kode, nama, hargaSewa, true);
        this.jenisTransmisi = jenisTransmisi;
    }

    public String getJenisTransmisi(){
        return jenisTransmisi;
    }

    @Override
    public double hitungBiaya(int lamaSewa) {
        double total = lamaSewa * getHargaSewa();
        if (jenisTransmisi.equalsIgnoreCase("Matik")){
            total += 10000 * lamaSewa;
        }
        return total;
    }

    @Override
    public String getInfo(){
        String status = isTersedia() ? "Tersedia" : "Tidak Tersedia";
        return "[MOBIL] kode : " + getKode() +  " | Nama : " + getNama() + " | Transmisi : " + getJenisTransmisi() + " | Tarif : Rp. " + String.format("%,.0f", getHargaSewa()) + "/hari" + " | Status : " + status;
    }
}
