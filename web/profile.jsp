<html>
<head>
    <title>Add Profile</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <div class="form-card">
        <h2>Add New Student Profile</h2>
        <form action="ProfileServlet" method="post">
            <input type="hidden" name="action" value="add">
            <label>Student ID:</label><input type="text" name="studentId" required>
            <label>Name:</label><input type="text" name="name" required>
            <label>Programme:</label><input type="text" name="programme" required>
            <label>Email:</label><input type="email" name="email" required>
            <label>Hobby:</label><input type="text" name="hobby">
            <input type="submit" value="Add Profile" class="submit-btn">
        </form>
        <div class="footer-links"><a href="ProfileServlet">View All Profiles</a></div>
    </div>
</body>
</html>