package com.HealthWallet.DaoImpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.HealthWallet.Dao.VitalsDao;
import com.HealthWallet.model.Vital;
import com.HealthWallet.util.DBconnection;

public class VitalsDaoImpl implements VitalsDao {

    private static final String INSERT ="INSERT INTO vitals(userId,vitalType,vitalValue,recordedDate) VALUES(?,?,?,?)";
    private static final String FETCH = "SELECT * FROM vitals WHERE userId=? ORDER BY recordedDate";

    @Override
    public boolean addVital(Vital vital) {

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT)) {

            ps.setInt(1, vital.getUserId());
            ps.setString(2, vital.getVitalType());
            ps.setString(3, vital.getVitalValue());
            ps.setTimestamp(4, vital.getRecordedDate());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Vital> getVitalsByUser(int userId) {

        List<Vital> list = new ArrayList<>();

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(FETCH)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Vital v = new Vital();
                v.setVitalId(rs.getInt("vitalId"));
                v.setUserId(rs.getInt("userId"));
                v.setVitalType(rs.getString("vitalType"));
                v.setVitalValue(rs.getString("vitalValue"));
                v.setRecordedDate(rs.getTimestamp("recordedDate"));
                list.add(v);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
