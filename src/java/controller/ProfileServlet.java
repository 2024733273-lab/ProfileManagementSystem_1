package controller;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.ProfileBean;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {

    private final String url = "jdbc:derby://localhost:1527/student_profiles";
    private final String user = "app";
    private final String password = "app";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        String searchId = request.getParameter("searchId");

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");
            Connection conn = DriverManager.getConnection(url, user, password);

            if ("edit".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM APP.PROFILES WHERE ID = ?");
                pstmt.setInt(1, id);
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    ProfileBean p = new ProfileBean();
                    p.setId(rs.getInt("ID"));
                    p.setStudentId(rs.getString("STUDENT_ID"));
                    p.setName(rs.getString("NAME"));
                    p.setProgramme(rs.getString("PROGRAMME"));
                    p.setEmail(rs.getString("EMAIL"));
                    p.setHobby(rs.getString("HOBBY"));
                    request.setAttribute("profile", p);
                }
                conn.close();
                request.getRequestDispatcher("editProfile.jsp").forward(request, response);
            } else {
                ArrayList<ProfileBean> profileList = new ArrayList<>();
                PreparedStatement pstmt;
                
                if (searchId != null && !searchId.trim().isEmpty()) {
                    pstmt = conn.prepareStatement("SELECT * FROM APP.PROFILES WHERE STUDENT_ID LIKE ?");
                    pstmt.setString(1, "%" + searchId + "%");
                } else {
                    pstmt = conn.prepareStatement("SELECT * FROM APP.PROFILES");
                }

                ResultSet rs = pstmt.executeQuery();
                while (rs.next()) {
                    ProfileBean p = new ProfileBean();
                    p.setId(rs.getInt("ID"));
                    p.setStudentId(rs.getString("STUDENT_ID"));
                    p.setName(rs.getString("NAME"));
                    p.setEmail(rs.getString("EMAIL"));
                    p.setProgramme(rs.getString("PROGRAMME"));
                    p.setHobby(rs.getString("HOBBY"));
                    profileList.add(p);
                }
                conn.close();
                request.setAttribute("profiles", profileList);
                request.getRequestDispatcher("ViewProfiles.jsp").forward(request, response);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");
            Connection conn = DriverManager.getConnection(url, user, password);

            if ("add".equals(action)) {
                PreparedStatement pstmt = conn.prepareStatement("INSERT INTO APP.PROFILES (STUDENT_ID, NAME, PROGRAMME, EMAIL, HOBBY) VALUES (?, ?, ?, ?, ?)");
                pstmt.setString(1, request.getParameter("studentId"));
                pstmt.setString(2, request.getParameter("name"));
                pstmt.setString(3, request.getParameter("programme"));
                pstmt.setString(4, request.getParameter("email"));
                pstmt.setString(5, request.getParameter("hobby"));
                pstmt.executeUpdate();
            } else if ("update".equals(action)) {
                PreparedStatement pstmt = conn.prepareStatement("UPDATE APP.PROFILES SET STUDENT_ID=?, NAME=?, PROGRAMME=?, EMAIL=?, HOBBY=? WHERE ID=?");
                pstmt.setString(1, request.getParameter("studentId"));
                pstmt.setString(2, request.getParameter("name"));
                pstmt.setString(3, request.getParameter("programme"));
                pstmt.setString(4, request.getParameter("email"));
                pstmt.setString(5, request.getParameter("hobby"));
                pstmt.setInt(6, Integer.parseInt(request.getParameter("id")));
                pstmt.executeUpdate();
            } else if ("delete".equals(action)) {
                PreparedStatement pstmt = conn.prepareStatement("DELETE FROM APP.PROFILES WHERE ID=?");
                pstmt.setInt(1, Integer.parseInt(request.getParameter("id")));
                pstmt.executeUpdate();
            }
            conn.close();
        } catch (Exception e) { e.printStackTrace(); }
        response.sendRedirect("ProfileServlet");
    }
}