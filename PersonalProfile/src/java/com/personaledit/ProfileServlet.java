package com.personaledit;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ProfileServlet", urlPatterns = {"/submit-profile"})
public class ProfileServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String studentId = request.getParameter("studentId");
        String programme = request.getParameter("programme");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String introduction = request.getParameter("introduction");

        ProfileBean profile = new ProfileBean();

        profile.setStudentID(studentId);
        profile.setName(name);
        profile.setProgramme(programme);
        profile.setEmail(email);
        profile.setHobbies(hobbies);
        profile.setIntroduction(introduction);

        String sql = "INSERT INTO Profile "
                + "(studentID, name, programme, email, hobbies, introduction) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) {
                throw new ServletException(
                        "Unable to connect to the database.");
            }

            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, profile.getStudentID());
                pstmt.setString(2, profile.getName());
                pstmt.setString(3, profile.getProgramme());
                pstmt.setString(4, profile.getEmail());
                pstmt.setString(5, profile.getHobbies());
                pstmt.setString(6, profile.getIntroduction());

                pstmt.executeUpdate();
            }

            request.setAttribute("profile", profile);

            request.setAttribute("name", profile.getName());
            request.setAttribute("studentId", profile.getStudentID());
            request.setAttribute("programme", profile.getProgramme());
            request.setAttribute("email", profile.getEmail());
            request.setAttribute("hobbies", profile.getHobbies());
            request.setAttribute("introduction", profile.getIntroduction());

            RequestDispatcher dispatcher =
                    request.getRequestDispatcher("/profile.jsp");

            dispatcher.forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                    "Error saving profile to database.", e);
        }
    }
}
