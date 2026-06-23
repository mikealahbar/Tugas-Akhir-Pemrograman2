package dao;

import config.koneksi;
import model.Produk;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdukDAO {

    Connection conn = koneksi.getKoneksi();

    public void insert(Produk p) throws SQLException {
        // Tambahkan kolom harga ke dalam SQL INSERT
        String sql = "INSERT INTO produk(kode_produk,nama_produk,ukuran,warna,stok,harga) VALUES (?,?,?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, p.getKode());
        ps.setString(2, p.getNama());
        ps.setString(3, p.getUkuran());
        ps.setString(4, p.getWarna());
        ps.setInt(5, p.getStok());
        ps.setDouble(6, p.getHarga()); // Simpan harga

        ps.executeUpdate();
    }

    public void update(Produk p) throws SQLException {
        // Tambahkan kolom harga ke dalam SQL UPDATE berdasarkan kode produk
        String sql = "UPDATE produk SET nama_produk=?, ukuran=?, warna=?, stok=?, harga=? WHERE kode_produk=?";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, p.getNama());
        ps.setString(2, p.getUkuran());
        ps.setString(3, p.getWarna());
        ps.setInt(4, p.getStok());
        ps.setDouble(5, p.getHarga()); // Update harga
        ps.setString(6, p.getKode()); // Kondisi berdasarkan kode

        ps.executeUpdate();
    }

    // Method hapus menggunakan kode String (Sesuai panggilan di ProdukForm)
    public void deleteByKode(String kode) throws SQLException {
        String sql = "DELETE FROM produk WHERE kode_produk=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, kode);
        ps.executeUpdate();
    }

    public List<Produk> getAll() throws SQLException {
        List<Produk> list = new ArrayList<>();

        String sql = "SELECT * FROM produk";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Produk p = new Produk();
            p.setKode(rs.getString("kode_produk"));
            p.setNama(rs.getString("nama_produk"));
            p.setUkuran(rs.getString("ukuran"));
            p.setWarna(rs.getString("warna"));
            p.setStok(rs.getInt("stok"));
            p.setHarga(rs.getDouble("harga")); // Ambil data harga

            list.add(p);
        }

        return list;
    }

    public List<Produk> search(String keyword) throws SQLException {
        List<Produk> list = new ArrayList<>();

        String sql = "SELECT * FROM produk WHERE nama_produk LIKE ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Produk p = new Produk();
            p.setKode(rs.getString("kode_produk"));
            p.setNama(rs.getString("nama_produk"));
            p.setUkuran(rs.getString("ukuran"));
            p.setWarna(rs.getString("warna"));
            p.setStok(rs.getInt("stok"));
            p.setHarga(rs.getDouble("harga")); // Ambil data harga

            list.add(p);
        }

        return list;
    }

    // Sambungkan selectAll() milik form ke method getAll() yang mengambil dari database
    public List<Produk> selectAll() {
        try {
            return getAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}