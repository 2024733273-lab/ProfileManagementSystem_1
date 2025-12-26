<%@ page import="java.util.ArrayList, model.ProfileBean" %>
<html>
<head>
    <title>All Student Profiles</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <h2>All Student Profiles</h2>

    <div class="search-container">
        <form action="ProfileServlet" method="get" class="search-form">
            <input type="text" name="searchId" placeholder="Search by Student ID..." value="<%= request.getParameter("searchId") != null ? request.getParameter("searchId") : "" %>">
            <input type="submit" value="Search" class="action-btn edit-style">
            <a href="ProfileServlet" class="action-btn" style="background:#bbb; color:white;">Clear</a>
        </form>
    </div>

    <table>
        <tr>
            <th>No</th>
            <th>Student ID</th>
            <th class="wide-col">Name</th>
            <th>Programme</th>
            <th>Email</th>
            <th>Hobby</th>
            <th>Action</th>
        </tr>
        <%
            ArrayList<ProfileBean> list = (ArrayList<ProfileBean>) request.getAttribute("profiles");
            if (list != null && !list.isEmpty()) {
                int count = 1;
                for (ProfileBean p : list) {
        %>
        <tr>
            <td><%= count++ %></td>
            <td><%= p.getStudentId() %></td>
            <td><%= p.getName() %></td>
            <td><%= p.getProgramme() %></td>
            <td><%= p.getEmail() %></td>
            <td><%= p.getHobby() %></td>
            <td>
                <div class="action-container">
                    <a href="ProfileServlet?action=edit&id=<%= p.getId() %>" class="action-btn edit-style">Edit</a>
                    <form action="ProfileServlet" method="post" onsubmit="return confirm('Delete?');" style="margin:0;">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="<%= p.getId() %>">
                        <input type="submit" value="Delete" class="action-btn delete-style">
                    </form>
                </div>
            </td>
        </tr>
        <% } } else { %>
            <tr><td colspan="7">No student data found.</td></tr>
        <% } %>
    </table>
    <div class="footer-links"><a href="profile.jsp">Add New Student</a></div>
</body>
</html>