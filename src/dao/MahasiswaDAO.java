package dao;

import db.DBConnection;
import model.Mahasiswa;
import java.sql.*;
import java.util.ArrayList;

public class MahasiswaDAO {

    public static void insert(Mahasiswa m) {
        String sql = "INSERT INTO mahasiswa VALUES (?, ?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, m.getNpm());
            p.setString(2, m.getNama());
            p.setString(3, m.getJurusan());
            p.setInt(4, m.getAngkatan());
            p.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static ArrayList<Mahasiswa> getAll() {
        ArrayList<Mahasiswa> list = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa";

        try (Connection c = DBConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {

            while (r.next()) {
                list.add(new Mahasiswa(
                    r.getString("npm"),
                    r.getString("nama"),
                    r.getString("jurusan"),
                    r.getInt("angkatan")
                ));
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    public static void update(Mahasiswa m) {
        String sql = "UPDATE mahasiswa SET nama = ?, jurusan = ?, angkatan = ? WHERE npm = ?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, m.getNama());
            p.setString(2, m.getJurusan());
            p.setInt(3, m.getAngkatan());
            p.setString(4, m.getNpm());
            p.executeUpdate();

        } catch (Exception e) {
            System.out.println("Update error: " + e.getMessage());
        }
    }

    public static void delete(String npm) {
        String sql = "DELETE FROM mahasiswa WHERE npm = ?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, npm);
            p.executeUpdate();

        } catch (Exception e) {
            System.out.println("Delete error: " + e.getMessage());
        }
    }
}
