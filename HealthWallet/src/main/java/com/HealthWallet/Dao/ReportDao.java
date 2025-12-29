package com.HealthWallet.Dao;

import java.util.List;
import com.HealthWallet.model.Report;

public interface ReportDao {

    boolean saveReport(Report report);

    List<Report> getReportsByUser(int userId);

    Report getReportById(int reportId);
}
