package com.project.servlet;

import com.project.dao.LeaveDao;
import com.project.model.Employee;
import com.project.model.LeaveRequest;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Date;

@WebServlet("/applyLeave")
public class ApplyLeaveServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Employee employee = (Employee) session.getAttribute("user");

        LeaveRequest leave = new LeaveRequest();
        leave.setEmployee(employee);
        leave.setFromDate(Date.valueOf(request.getParameter("fromDate")));
        leave.setToDate(Date.valueOf(request.getParameter("toDate")));
        leave.setReason(request.getParameter("reason"));
        leave.setStatus("PENDING");

        LeaveDao dao = new LeaveDao();
        dao.saveLeave(leave);

        response.sendRedirect("viewLeaves");
    }
}