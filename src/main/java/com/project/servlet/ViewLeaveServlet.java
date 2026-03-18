package com.project.servlet;

import com.project.dao.LeaveDao;
import com.project.model.Employee;
import com.project.model.LeaveRequest;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/viewLeaves")
public class ViewLeaveServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Employee employee = (Employee) session.getAttribute("user");

        LeaveDao dao = new LeaveDao();
        List<LeaveRequest> leaves = dao.getLeavesByEmployeeId(employee.getId());

        request.setAttribute("leaves", leaves);
        request.getRequestDispatcher("viewLeaves.jsp").forward(request, response);
    }
}