<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
  <title>Dashboard</title>
</head>
<body>
<h2>Welcome, ${sessionScope.user.name}</h2>
<a href="applyLeave.jsp">Apply Leave</a><br><br>
<a href="viewLeaves">View Leave History</a><br><br>
<a href="logout.jsp">Logout</a>
</body>
</html>