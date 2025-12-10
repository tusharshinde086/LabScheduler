<%@ page import="com.labscheduler.model.User" %>
<%
    if(session.getAttribute("user") == null){
        response.sendRedirect("login.jsp");
        return;
    }
    User u = (User)session.getAttribute("user");
    if(u.getRole().equals("faculty")){
%>
        <h2 style="color:red;text-align:center;">Faculty cannot add schedules.</h2>
<%
        return;
    }
%>

<html>
<head>
    <title>Add Schedule</title>
    <link rel="stylesheet" href="assest/css/style.css">
</head>
<body>

<%@ include file="header.jsp" %>

<h2>Add Schedule</h2>

<div class="container">
<form action="addSchedule" method="post">
    Lab: <input type="text" name="lab">
    Date: <input type="date" name="date">
    Time: <input type="time" name="time">
    Faculty: <input type="text" name="faculty">
    Subject: <input type="text" name="subject">
    <input type="submit" value="Save" class="btn">
</form>
</div>

<%@ include file="footer.jsp" %>

</body>
</html>
