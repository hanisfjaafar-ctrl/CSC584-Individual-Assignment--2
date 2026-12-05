package com.personaledit;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "DeleteProfileServlet",
        urlPatterns = {"/delete-profile"})
public class DeleteProfileServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String studentID = request.getParameter("studentID");

        if (studentID == null || studentID.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Student ID is required.");
            return;
        }

        String sql = "DELETE FROM Profile WHERE studentID = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) {
                throw new ServletException(
                        "Unable to connect to the database.");
            }

            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, studentID);

                int rowsDeleted = pstmt.executeUpdate();

                if (rowsDeleted > 0) {
                    System.out.println(
                            "Profile deleted successfully: " + studentID);
                } else {
                    System.out.println(
                            "No profile found for Student ID: " + studentID);
                }
            }

            response.sendRedirect(
                    request.getContextPath() + "/view-profiles");

        } catch (SQLException e) {

            throw new ServletException(
                    "Error deleting student profile.", e);
        }
    }
}
