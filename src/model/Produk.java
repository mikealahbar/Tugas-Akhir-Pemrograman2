package model;

public class Produk {

    private String kode;
    private String nama;
    private String ukuran;
    private String warna;
    private int stok;
    private double harga;

    public String getKode() { return kode; }
    public void setKode(String kode) { this.kode = kode; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getUkuran() { return ukuran; }
    public void setUkuran(String ukuran) { this.ukuran = ukuran; }

    public String getWarna() { return warna; }
    public void setWarna(String warna) { this.warna = warna; }

    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }
}