package com.personaledit;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ViewProfilesServlet",
        urlPatterns = {"/view-profiles"})
public class ViewProfilesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        List<ProfileBean> profiles = new ArrayList<>();

        String sql = "SELECT * FROM Profile";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) {
                throw new ServletException(
                        "Unable to connect to the database.");
            }

            try (PreparedStatement pstmt =
                    conn.prepareStatement(sql);
                 ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    ProfileBean profile = new ProfileBean();

                    profile.setStudentID(rs.getString("studentID"));
                    profile.setName(rs.getString("name"));
                    profile.setProgramme(rs.getString("programme"));
                    profile.setEmail(rs.getString("email"));
                    profile.setHobbies(rs.getString("hobbies"));
                    profile.setIntroduction(
                            rs.getString("introduction"));

                    profiles.add(profile);
                }
            }

            request.setAttribute("profiles", profiles);

            request.getRequestDispatcher("/viewProfiles.jsp")
                    .forward(request, response);

        } catch (java.sql.SQLException e) {

            throw new ServletException(
                    "Error retrieving profile records.", e);
        }
    }
}
