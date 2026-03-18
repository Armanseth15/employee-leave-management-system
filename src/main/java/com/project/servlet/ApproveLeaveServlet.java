package com.project.servlet;

import com.project.dao.LeaveDao;
import com.project.model.LeaveRequest;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/approveLeave")
public class ApproveLeaveServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int leaveId = Integer.parseInt(request.getParameter("id"));

        LeaveDao dao = new LeaveDao();
        LeaveRequest leave = dao.getLeaveById(leaveId);
        leave.setStatus("APPROVED");
        dao.updateLeave(leave);

        response.sendRedirect("adminPanel");
    }
}