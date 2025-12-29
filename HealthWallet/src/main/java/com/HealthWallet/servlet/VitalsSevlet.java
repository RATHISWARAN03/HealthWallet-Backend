package com.HealthWallet.servlet;

import com.HealthWallet.DaoImpl.VitalsDaoImpl;
import com.HealthWallet.model.Vital;
import com.google.gson.Gson;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet("/vitals") 
public class VitalsSevlet extends HttpServlet {

    private VitalsDaoImpl dao = new VitalsDaoImpl();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int userId = Integer.parseInt(req.getParameter("userId"));

        List<Vital> vitals = dao.getVitalsByUser(userId);

        resp.setContentType("application/json");
        resp.getWriter().print(gson.toJson(vitals));
    }
}

