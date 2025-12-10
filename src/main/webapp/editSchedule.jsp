<%@ page import="com.labscheduler.model.Schedule, com.labscheduler.model.User" %>

<%
    if(session.getAttribute("user") == null){
        response.sendRedirect("login.jsp");
        return;
    }
    User u = (User)session.getAttribute("user");
    if(u.getRole().equals("faculty")){
%>
        <h2 style="color:red;text-align:center;">Faculty cannot edit schedules.</h2>
<%
        return;
    }
    Schedule s = (Schedule) request.getAttribute("schedule");
%>

<html>
<head>
    <title>Edit</title>
    <link rel="stylesheet" href="assest/css/style.css">
</head>
<body>

<%@ include file="header.jsp" %>

<h2>Edit Schedule</h2>

<div class="container">
<form action="updateSchedule" method="post">
    <input type="hidden" name="id" value="<%=s.getId()%>">

    Lab: <input type="text" name="lab" value="<%=s.getLab()%>">
    Date: <input type="date" name="date" value="<%=s.getDate()%>">
    Time: <input type="time" name="time" value="<%=s.getTime()%>">
    Faculty: <input type="text" name="faculty" value="<%=s.getFaculty()%>">
    Subject: <input type="text" name="subject" value="<%=s.getSubject()%>">

    <input type="submit" class="btn" value="Update">
</form>
</div>

<%@ include file="footer.jsp" %>

</body>
</html>
