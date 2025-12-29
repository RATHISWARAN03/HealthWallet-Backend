package com.HealthWallet.servlet;

import java.io.IOException;
import java.util.List;

import com.HealthWallet.Dao.ReportDao;
import com.HealthWallet.DaoImpl.ReportDaoImpl;
import com.HealthWallet.model.Report;
import com.HealthWallet.model.Users;
import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/reports")
public class ReportServlet extends HttpServlet {

    private final ReportDao reportDao = new ReportDaoImpl();
    private final Gson gson = new Gson();

    // 🔹 GET: Fetch reports of logged-in user
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        Users user = (Users) session.getAttribute("user");
        System.out.println("Logged in userId = " + user.getUserId());

        try {
            List<Report> reports = reportDao.getReportsByUser(user.getUserId());

            resp.setContentType("application/json");
            resp.setCharacterEncoding("UTF-8");
            resp.getWriter().write(gson.toJson(reports));

        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    // 🔹 POST: Upload report metadata
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        Users user = (Users) session.getAttribute("user");

        // Read JSON body
        Report report = gson.fromJson(req.getReader(), Report.class);

        // Attach logged-in user
        report.setUserId(user.getUserId());

        boolean saved = reportDao.saveReport(report);

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.getWriter().write("{\"success\": " + saved + "}");
    }
}
