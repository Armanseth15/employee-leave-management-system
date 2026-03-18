package com.project.servlet;

import com.project.dao.EmployeeDao;
import com.project.model.Employee;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Employee employee = new Employee(name, email, password, "EMPLOYEE");
        EmployeeDao dao = new EmployeeDao();
        dao.saveEmployee(employee);

        response.sendRedirect("login.jsp");
    }
}