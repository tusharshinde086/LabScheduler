<%@ page import="com.labscheduler.model.User" %>
<%
    if(session.getAttribute("user") == null){
        response.sendRedirect("login.jsp");
        return;
    }
%>

<html>
<head>
    <title>Dashboard</title>
    <link rel="stylesheet" href="assest/css/style.css">
</head>
<body>



<h2>Dashboard</h2>

<div class="container">
    <h3>Welcome, <%=((User)session.getAttribute("user")).getUsername()%></h3>

    <a class="btn" href="addSchedule.jsp">Add Schedule</a><br><br>
    <a class="btn" href="viewSchedules">View Schedules</a><br><br>
    <a class="btn" href="search.jsp">Search</a><br><br>
    <a class="btn-danger" href="logout">Logout</a>
</div>

<%@ include file="footer.jsp" %>

</body>
</html>
