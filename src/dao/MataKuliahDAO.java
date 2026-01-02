package dao;

import db.DBConnection;
import model.MataKuliah;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MataKuliahDAO {

    public static void insert(MataKuliah mk) {
        String sql = "INSERT INTO matakuliah (kode_mk, nama_mk, sks) VALUES (?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, mk.getKodeMk());
            p.setString(2, mk.getNamaMk());
            p.setInt(3, mk.getSks());
            p.executeUpdate();

        } catch (Exception e) {
            System.out.println("Insert error: " + e.getMessage());
        }
    }

    public static List<MataKuliah> getAll() {
        List<MataKuliah> list = new ArrayList<>();
        String sql = "SELECT * FROM matakuliah";

        try (Connection c = DBConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {

            while (r.next()) {
                list.add(new MataKuliah(
                    r.getString("kode_mk"),
                    r.getString("nama_mk"),
                    r.getInt("sks")
                ));
            }

        } catch (Exception e) {
            System.out.println("GetAll error: " + e.getMessage());
        }
        return list;
    }

    public static void update(MataKuliah mk) {
        String sql = "UPDATE matakuliah SET nama_mk = ?, sks = ? WHERE kode_mk = ?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, mk.getNamaMk());
            p.setInt(2, mk.getSks());
            p.setString(3, mk.getKodeMk());
            p.executeUpdate();

        } catch (Exception e) {
            System.out.println("Update error: " + e.getMessage());
        }
    }

    public static void delete(String kodeMk) {
        String sql = "DELETE FROM matakuliah WHERE kode_mk = ?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, kodeMk);
            p.executeUpdate();

        } catch (Exception e) {
            System.out.println("Delete error: " + e.getMessage());
        }
    }
}
