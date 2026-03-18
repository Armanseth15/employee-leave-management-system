package com.project.servlet;

import com.project.dao.EmployeeDao;
import com.project.model.Employee;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        EmployeeDao dao = new EmployeeDao();
        Employee employee = dao.getByEmailAndPassword(email, password);

        if (employee != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", employee);

            if ("ADMIN".equals(employee.getRole())) {
                response.sendRedirect("adminPanel");
            } else {
                response.sendRedirect("dashboard.jsp");
            }
        } else {
            response.getWriter().println("Invalid credentials");
        }
    }
}