package UAP;

public abstract class Kendaraan {
    private String kode;
    private String nama;
    private double hargaSewa;
    private boolean tersedia;

    public Kendaraan (String kode, String nama, double hargaSewa, boolean tersedia) {
        this.kode = kode;
        this.nama = nama;
        this.hargaSewa = hargaSewa;
        this.tersedia = true;
    }

    public String getKode(){
        return kode;
    }

    public String getNama(){
        return nama;
    }

    public double getHargaSewa(){
        return hargaSewa;
    }

    public boolean isTersedia(){
        return tersedia;
    }

    public void setTersedia(boolean tersedia){
        this.tersedia = tersedia;
    }

    public abstract double hitungBiaya(int lamaSewa);

    public abstract String getInfo();

}