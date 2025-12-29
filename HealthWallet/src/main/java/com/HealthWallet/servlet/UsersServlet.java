package com.HealthWallet.servlet;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import com.HealthWallet.DaoImpl.UserDaoImpl;
import com.HealthWallet.model.Users;
import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/api/loginServlet")
public class UsersServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        Gson gson = new Gson();
        Users loginUser = gson.fromJson(req.getReader(), Users.class);

        UserDaoImpl dao = new UserDaoImpl();
        Users dbUser = dao.getUser(loginUser.getEmail());

        Map<String, Object> responseMap = new HashMap<>();
        if (dbUser != null &&
            dbUser.getPassword() != null &&
            loginUser.getPassword() != null &&
            dbUser.getPassword().equals(loginUser.getPassword())) {

            HttpSession session = req.getSession(true);
            session.setAttribute("user", dbUser);
            dbUser.setPassword(null);

            responseMap.put("success", true);
            responseMap.put("user", dbUser);   
        } else {
            responseMap.put("success", false);
        }
        resp.getWriter().write(gson.toJson(responseMap));
    }
}
