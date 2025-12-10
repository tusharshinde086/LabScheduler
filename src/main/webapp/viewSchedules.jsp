<%@ page import="java.util.*, com.labscheduler.model.Schedule, com.labscheduler.model.User" %>
<%
    if(session.getAttribute("user") == null){
        response.sendRedirect("login.jsp");
        return;
    }
    User u = (User)session.getAttribute("user");
%>

<html>
<head>
    <title>Schedules</title>
    <link rel="stylesheet" href="assest/css/style.css">
    <script>
        function confirmDelete(){
            return confirm("Are you sure you want to delete this schedule?");
        }
    </script>
</head>
<body>

<%@ include file="header.jsp" %>

<h2>All Schedules</h2>

<table>
    <tr>
        <th>ID</th>
        <th>Lab</th>
        <th>Date</th>
        <th>Time</th>
        <th>Faculty</th>
        <th>Subject</th>
        <th>Action</th>
    </tr>

    <%
        List<Schedule> list = (List<Schedule>) request.getAttribute("list");
        for(Schedule s : list){
    %>
    <tr>
        <td><%=s.getId()%></td>
        <td><%=s.getLab()%></td>
        <td><%=s.getDate()%></td>
        <td><%=s.getTime()%></td>
        <td><%=s.getFaculty()%></td>
        <td><%=s.getSubject()%></td>

        <td>
            <a class="btn" href="editSchedule?id=<%=s.getId()%>">Edit</a>

            <% if(u.getRole().equals("admin")) { %>
            <a class="btn-danger" onclick="return confirmDelete()" 
               href="deleteSchedule?id=<%=s.getId()%>">Delete</a>
            <% } %>
        </td>
    </tr>
    <% } %>
</table>

<%@ include file="footer.jsp" %>

</body>
</html>
