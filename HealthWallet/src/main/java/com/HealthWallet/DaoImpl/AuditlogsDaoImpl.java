package com.HealthWallet.DaoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.HealthWallet.Dao.AuditlogsDao;
import com.HealthWallet.model.Auditlogs;
import com.HealthWallet.util.DBconnection;

public class AuditlogsDaoImpl implements AuditlogsDao{

    private static final String INSERT ="INSERT INTO auditlogs (userId, reportId, action, updateTime) VALUES (?, ?, ?, CURRENT_TIMESTAMP)";
@Override
    public void log(Auditlogs log) {
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT)) {

            ps.setInt(1, log.getUserId());
            ps.setInt(2, log.getReportId());
            ps.setString(3, log.getAction());

            int executeUpdate = ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
