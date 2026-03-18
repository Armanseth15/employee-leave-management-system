<%@ page import="java.util.List" %>
<%@ page import="com.project.model.LeaveRequest" %>
<!DOCTYPE html>
<html>
<head>
  <title>Admin Panel</title>
</head>
<body>
<h2>Admin Panel - Leave Requests</h2>

<table border="1">
  <tr>
    <th>Employee</th>
    <th>From</th>
    <th>To</th>
    <th>Reason</th>
    <th>Status</th>
    <th>Action</th>
  </tr>

  <%
    List<LeaveRequest> allLeaves = (List<LeaveRequest>) request.getAttribute("allLeaves");
    if (allLeaves != null) {
      for (LeaveRequest l : allLeaves) {
  %>
  <tr>
    <td><%= l.getEmployee().getName() %></td>
    <td><%= l.getFromDate() %></td>
    <td><%= l.getToDate() %></td>
    <td><%= l.getReason() %></td>
    <td><%= l.getStatus() %></td>
    <td>
      <a href="approveLeave?id=<%= l.getLeaveId() %>">Approve</a>
      |
      <a href="rejectLeave?id=<%= l.getLeaveId() %>">Reject</a>
    </td>
  </tr>
  <%
      }
    }
  %>
</table>
</body>
</html>