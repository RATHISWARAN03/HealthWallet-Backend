package com.HealthWallet.servlet;
import java.io.IOException;

import com.HealthWallet.DaoImpl.UserDaoImpl;
import com.HealthWallet.model.Users;
import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/registerServlet")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Gson gson = new Gson();
        Users users = gson.fromJson(req.getReader(), Users.class);
        
        System.out.println("Name: " + users.getName());
        System.out.println("Email: " + users.getEmail());
        System.out.println("Password: " + users.getPassword());
        System.out.println("Phone: " + users.getPhone());
        System.out.println("Role: " + users.getRole());

        if (users.getPassword() == null || users.getPassword().isEmpty()) {
            throw new RuntimeException("Password is missing");
        }

        UserDaoImpl userDaoImpl = new UserDaoImpl();
        boolean saved = userDaoImpl.setUser(users);

        resp.setContentType("application/json");
        resp.getWriter().write("{\"success\": " + saved + "}");
    }
}
