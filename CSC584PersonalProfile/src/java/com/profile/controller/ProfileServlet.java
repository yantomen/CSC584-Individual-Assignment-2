
package com.profile.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {

    private static final String DB_URL =
            "jdbc:derby://localhost:1527/StudentProfilesDB";

    private static final String DB_USER = "app";
    private static final String DB_PASSWORD = "app";

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // Receive form data
        ProfileBean profile = new ProfileBean();

        profile.setStudentID(request.getParameter("studentId"));
        profile.setName(request.getParameter("name"));
        profile.setProgramme(request.getParameter("programme"));
        profile.setEmail(request.getParameter("email"));
        profile.setHobbies(request.getParameter("hobbies"));
        profile.setIntroduction(request.getParameter("introduction"));

        String sql = "INSERT INTO Profile "
                + "(studentID, name, programme, email, hobbies, introduction) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            try (Connection connection = DriverManager.getConnection(
                    DB_URL, DB_USER, DB_PASSWORD);
                 PreparedStatement statement =
                    connection.prepareStatement(sql)) {

                statement.setString(1, profile.getStudentID());
                statement.setString(2, profile.getName());
                statement.setString(3, profile.getProgramme());
                statement.setString(4, profile.getEmail());
                statement.setString(5, profile.getHobbies());
                statement.setString(6, profile.getIntroduction());

                statement.executeUpdate();
            }

            // Send profile information to JSP
            request.setAttribute("profile", profile);
            request.setAttribute("name", profile.getName());
            request.setAttribute("studentId", profile.getStudentID());
            request.setAttribute("programme", profile.getProgramme());
            request.setAttribute("email", profile.getEmail());
            request.setAttribute("hobbies", profile.getHobbies());
            request.setAttribute("introduction", profile.getIntroduction());

            request.getRequestDispatcher("profile.jsp")
                    .forward(request, response);

        } catch (ClassNotFoundException | SQLException e) {
            throw new ServletException("Unable to save profile to database.", e);
        }
    }
}


