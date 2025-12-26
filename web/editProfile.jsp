<%@ page import="model.ProfileBean" %>
<html>
<head>
    <title>Edit Profile</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <div class="form-card">
        <% ProfileBean p = (ProfileBean) request.getAttribute("profile"); %>
        <h2>Edit Student Profile</h2>
        <form action="ProfileServlet" method="post">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="id" value="<%= p.getId() %>">

            <label>Student ID:</label>
            <input type="text" name="studentId" value="<%= p.getStudentId() %>" required>

            <label>Name:</label>
            <input type="text" name="name" value="<%= p.getName() %>" required>

            <label>Programme:</label>
            <input type="text" name="programme" value="<%= p.getProgramme() %>" required>

            <label>Email:</label>
            <input type="email" name="email" value="<%= p.getEmail() %>" required>

            <label>Hobby:</label>
            <input type="text" name="hobby" value="<%= p.getHobby() %>">

            <input type="submit" value="Update Profile" class="submit-btn">
        </form>
        <div class="footer-links">
            <a href="ProfileServlet">Cancel</a>
        </div>
    </div>
</body>
</html>