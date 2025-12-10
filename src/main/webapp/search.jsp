<%@ page import="com.labscheduler.model.User"%>

<%
    if(session.getAttribute("user") == null){
        response.sendRedirect("login.jsp");
        return;
    }
%>

<html>
<head>
    <title>Search</title>
    <link rel="stylesheet" href="assest/css/style.css">
</head>
<body>

<%@ include file="header.jsp" %>

<h2>Search Schedule</h2>

<div class="container">
<form action="searchSchedule" method="get">
    Faculty Name: <input type="text" name="faculty">
    <input type="submit" value="Search" class="btn">
</form>
</div>

<%@ include file="footer.jsp" %>

</body>
</html>
