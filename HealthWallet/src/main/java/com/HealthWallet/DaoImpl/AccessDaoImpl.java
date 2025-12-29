package com.HealthWallet.DaoImpl;

import java.sql.*;
import com.HealthWallet.util.DBconnection;

public class AccessDaoImpl {

    private static final String INSERT = "INSERT INTO accesspermission (reportId, ownerId, sharedId, accessType, expiryDate) VALUES (?, ?, ?, ?, DATE_ADD(CURRENT_DATE, INTERVAL 30 DAY))";
    private static final String CHECK = "SELECT * FROM accesspermission WHERE reportId=? AND sharedId=? AND accessType=? AND expiryDate >= CURRENT_DATE";

    public boolean grantAccess(int reportId, int ownerId, int sharedId, String accessType) {
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT)) {

            ps.setInt(1, reportId);
            ps.setInt(2, ownerId);
            ps.setInt(3, sharedId);
            ps.setString(4, accessType);

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean hasAccess(int reportId, int userId, String accessType) {
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(CHECK)) {

            ps.setInt(1, reportId);
            ps.setInt(2, userId);
            ps.setString(3, accessType);

            return ps.executeQuery().next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
