package com.HealthWallet.servlet;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

import com.HealthWallet.Dao.ReportDao;
import com.HealthWallet.DaoImpl.ReportDaoImpl;
import com.HealthWallet.model.Report;
import com.HealthWallet.model.Users;
import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

@WebServlet("/uploadReport")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,    
    maxFileSize = 10 * 1024 * 1024,       
    maxRequestSize = 20 * 1024 * 1024     
)
public class UpdateServlet extends HttpServlet {

    private final ReportDao reportDao = new ReportDaoImpl();
    private final Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        Users user = (Users) session.getAttribute("user");
        String reportName = req.getParameter("reportName");
        String fileType = req.getParameter("fileType");

        Part filePart = req.getPart("file");
        if (filePart == null || filePart.getSize() == 0) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        String uploadPath = getServletContext().getRealPath("/uploads");
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        String originalFileName = Paths
                .get(filePart.getSubmittedFileName())
                .getFileName()
                .toString();

        String storedFileName = System.currentTimeMillis() + "_" + originalFileName;
        filePart.write(uploadPath + File.separator + storedFileName);
        Report report = new Report();
        report.setUserId(user.getUserId());
        report.setReportName(reportName);
        report.setFileType(fileType);
        report.setFileURL(storedFileName);

        boolean saved = reportDao.saveReport(report);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.getWriter().write("{\"success\": " + saved + "}");
    }
}
