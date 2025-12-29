package com.HealthWallet.DaoImpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.HealthWallet.Dao.ReportDao;
import com.HealthWallet.model.*;
import com.HealthWallet.util.DBconnection;

public class ReportDaoImpl implements ReportDao {

    private static final String INSERT_REPORT = "INSERT INTO reports (userId, reportName, fileURL, fileType, uploaded) VALUES (?, ?, ?, ?, CURRENT_TIMESTAMP)";
    private static final String GET_BY_USER ="SELECT * FROM reports WHERE userId = ? ORDER BY uploaded DESC";
    private static final String GET_BY_ID ="SELECT * FROM reports WHERE reportId = ?";

    @Override
    public boolean saveReport(Report report) {

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_REPORT)) {

            ps.setInt(1, report.getUserId());
            ps.setString(2, report.getReportName());
            ps.setString(3, report.getFileURL());
            ps.setString(4, report.getFileType());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Report> getReportsByUser(int userId) {

        List<Report> reports = new ArrayList<>();

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_BY_USER)) {

            ps.setInt(1, userId);     

            try (ResultSet rs = ps.executeQuery()) {  
                while (rs.next()) {
                    Report r = new Report();
                    r.setReportId(rs.getInt("reportId"));
                    r.setUserId(rs.getInt("userId"));
                    r.setReportName(rs.getString("reportName"));
                    r.setFileURL(rs.getString("fileURL"));
                    r.setFileType(rs.getString("fileType"));
                    r.setUploaded(rs.getTimestamp("uploaded"));
                    reports.add(r);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return reports;
    }


    @Override
    public Report getReportById(int reportId) {

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_BY_ID)) {

            ps.setInt(1, reportId);    

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Report r = new Report();
                    r.setReportId(rs.getInt("reportId"));
                    r.setUserId(rs.getInt("userId"));
                    r.setReportName(rs.getString("reportName"));
                    r.setFileURL(rs.getString("fileURL"));
                    r.setFileType(rs.getString("fileType"));
                    r.setUploaded(rs.getTimestamp("uploaded"));
                    return r;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


}
