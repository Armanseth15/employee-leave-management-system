package com.project.servlet;

import com.project.dao.LeaveDao;
import com.project.model.LeaveRequest;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/adminPanel")
public class AdminPanelServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        LeaveDao dao = new LeaveDao();
        List<LeaveRequest> allLeaves = dao.getAllLeaves();

        request.setAttribute("allLeaves", allLeaves);
        request.getRequestDispatcher("adminPanel.jsp").forward(request, response);
    }
}