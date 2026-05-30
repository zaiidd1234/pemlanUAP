package UAP;
public class Elsee extends Exception {
    public Elsee(String kode){
        super("Kendaraan dengan kode : " + kode + " gagal disewa. Alasan : Kendaraan sedang disewa atau tidak ditemukan.");
    }
}