<%@ page import="java.util.List" %>
<%@ page import="com.project.model.LeaveRequest" %>
<!DOCTYPE html>
<html>
<head>
  <title>My Leaves</title>
</head>
<body>
<h2>My Leave History</h2>

<table border="1">
  <tr>
    <th>From</th>
    <th>To</th>
    <th>Reason</th>
    <th>Status</th>
  </tr>

  <%
    List<LeaveRequest> leaves = (List<LeaveRequest>) request.getAttribute("leaves");
    if (leaves != null) {
      for (LeaveRequest l : leaves) {
  %>
  <tr>
    <td><%= l.getFromDate() %></td>
    <td><%= l.getToDate() %></td>
    <td><%= l.getReason() %></td>
    <td><%= l.getStatus() %></td>
  </tr>
  <%
      }
    }
  %>
</table>
</body>
</html>