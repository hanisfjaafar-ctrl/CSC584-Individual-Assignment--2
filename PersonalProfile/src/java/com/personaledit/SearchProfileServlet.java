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

@WebServlet(name = "SearchProfileServlet",
        urlPatterns = {"/search-profile"})
public class SearchProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");

        List<ProfileBean> profiles = new ArrayList<>();

        if (keyword != null && !keyword.trim().isEmpty()) {

            String sql = "SELECT * FROM Profile "
                    + "WHERE studentID LIKE ? OR name LIKE ?";

            try (Connection conn = DBConnection.getConnection()) {

                if (conn == null) {
                    throw new ServletException(
                            "Unable to connect to the database.");
                }

                try (PreparedStatement pstmt =
                        conn.prepareStatement(sql)) {

                    String searchValue = "%" + keyword.trim() + "%";

                    pstmt.setString(1, searchValue);
                    pstmt.setString(2, searchValue);

                    try (ResultSet rs = pstmt.executeQuery()) {

                        while (rs.next()) {

                            ProfileBean profile = new ProfileBean();

                            profile.setStudentID(
                                    rs.getString("studentID"));

                            profile.setName(
                                    rs.getString("name"));

                            profile.setProgramme(
                                    rs.getString("programme"));

                            profile.setEmail(
                                    rs.getString("email"));

                            profile.setHobbies(
                                    rs.getString("hobbies"));

                            profile.setIntroduction(
                                    rs.getString("introduction"));

                            profiles.add(profile);
                        }
                    }
                }

            } catch (java.sql.SQLException e) {

                throw new ServletException(
                        "Error searching student profiles.", e);
            }
        }

        request.setAttribute("profiles", profiles);
        request.setAttribute("keyword", keyword);

        request.getRequestDispatcher("/searchProfile.jsp")
                .forward(request, response);
    }
}
