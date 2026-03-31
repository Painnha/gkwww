package com.example.demo.daoImpl;
import com.example.demo.dao.ToanhaDAO;
import com.example.demo.model.Toanha;
import com.example.demo.utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ToanhaDAOImpl implements ToanhaDAO {

    @Override
    public List<Toanha> getAll() {
        List<Toanha> list = new ArrayList<>();
        String sql = "SELECT * FROM TOANHA";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Toanha(
                        rs.getString("MATOA"),
                        rs.getString("TENTOA"),
                        rs.getString("DIACHI"),
                        rs.getString("CHUTOA")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
