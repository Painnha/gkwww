package com.example.demo.daoImpl;
import com.example.demo.dao.CanhoDAO;
import com.example.demo.model.Canho;
import com.example.demo.utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CanhoDAOImpl implements CanhoDAO {

    // a. Lấy tất cả căn hộ
    @Override
    public List<Canho> getAll() {
        List<Canho> list = new ArrayList<>();
        String sql = "SELECT * FROM CANHO";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Canho c = new Canho(
                        rs.getString("MACANHO"),
                        rs.getString("TENCANHO"),
                        rs.getDouble("GIATHUE"),
                        rs.getDouble("DIENTICH"),
                        rs.getString("HINHANH"),
                        rs.getString("MATOA")
                );
                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // b. Chi tiết
    @Override
    public Canho getById(String id) {
        String sql = "SELECT * FROM CANHO WHERE MACANHO = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Canho(
                        rs.getString("MACANHO"),
                        rs.getString("TENCANHO"),
                        rs.getDouble("GIATHUE"),
                        rs.getDouble("DIENTICH"),
                        rs.getString("HINHANH"),
                        rs.getString("MATOA")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // c. Theo tòa
    @Override
    public List<Canho> getByMaToa(String maToa) {
        List<Canho> list = new ArrayList<>();
        String sql = "SELECT * FROM CANHO WHERE MATOA = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maToa);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Canho(
                        rs.getString("MACANHO"),
                        rs.getString("TENCANHO"),
                        rs.getDouble("GIATHUE"),
                        rs.getDouble("DIENTICH"),
                        rs.getString("HINHANH"),
                        rs.getString("MATOA")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // d. Search
    @Override
    public List<Canho> searchByName(String name) {
        List<Canho> list = new ArrayList<>();
        String sql = "SELECT * FROM CANHO WHERE TENCANHO LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Canho(
                        rs.getString("MACANHO"),
                        rs.getString("TENCANHO"),
                        rs.getDouble("GIATHUE"),
                        rs.getDouble("DIENTICH"),
                        rs.getString("HINHANH"),
                        rs.getString("MATOA")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // e. Update
    @Override
    public boolean update(Canho c) {
        String sql = "UPDATE CANHO SET TENCANHO=?, GIATHUE=?, DIENTICH=?, HINHANH=?, MATOA=? WHERE MACANHO=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getTenCanHo());
            ps.setDouble(2, c.getGiaThue());
            ps.setDouble(3, c.getDienTich());
            ps.setString(4, c.getHinhAnh());
            ps.setString(5, c.getMaToa());
            ps.setString(6, c.getMaCanHo());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
