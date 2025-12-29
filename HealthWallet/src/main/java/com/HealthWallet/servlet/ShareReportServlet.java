package com.HealthWallet.servlet;

import java.io.IOException;

import com.HealthWallet.DaoImpl.AccessDaoImpl;
import com.HealthWallet.DaoImpl.AuditlogsDaoImpl;
import com.HealthWallet.model.Auditlogs;
import com.HealthWallet.model.Users;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/shareReport")
public class ShareReportServlet extends HttpServlet {

    private final AccessDaoImpl accessDao = new AccessDaoImpl();
    private final AuditlogsDaoImpl auditDao = new AuditlogsDaoImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        Users owner = (Users) session.getAttribute("user");

        int reportId = Integer.parseInt(req.getParameter("reportId"));
        int sharedId = Integer.parseInt(req.getParameter("sharedId"));
        String accessType = req.getParameter("accessType");

        boolean success = accessDao.grantAccess(
            reportId,
            owner.getUserId(),
            sharedId,
            accessType
        );

        if (success) {
            Auditlogs log = new Auditlogs(owner.getUserId(),reportId,"SHARE_REPORT");
            auditDao.log(log);
        }

        resp.setContentType("application/json");
        resp.getWriter().write("{\"success\": " + success + "}");
    }
}
	