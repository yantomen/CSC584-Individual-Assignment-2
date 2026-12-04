
package com.profile.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/SearchProfileServlet")
public class SearchProfileServlet extends HttpServlet {

    private static final String DB_URL =
            "jdbc:derby://localhost:1527/StudentProfilesDB";

    private static final String DB_USER = "app";
    private static final String DB_PASSWORD = "app";

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");

        List<ProfileBean> profiles = new ArrayList<>();

        String sql = "SELECT * FROM Profile "
                + "WHERE studentID LIKE ? OR name LIKE ?";

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            try (Connection connection = DriverManager.getConnection(
                    DB_URL, DB_USER, DB_PASSWORD);
                 PreparedStatement statement =
                    connection.prepareStatement(sql)) {

                statement.setString(1, "%" + keyword + "%");
                statement.setString(2, "%" + keyword + "%");

                try (ResultSet result = statement.executeQuery()) {

                    while (result.next()) {

                        ProfileBean profile = new ProfileBean();

                        profile.setStudentID(
                                result.getString("studentID"));
                        profile.setName(result.getString("name"));
                        profile.setProgramme(
                                result.getString("programme"));
                        profile.setEmail(result.getString("email"));
                        profile.setHobbies(result.getString("hobbies"));
                        profile.setIntroduction(
                                result.getString("introduction"));

                        profiles.add(profile);
                    }
                }
            }

            request.setAttribute("profiles", profiles);
            request.setAttribute("keyword", keyword);

            request.getRequestDispatcher("viewProfiles.jsp")
                    .forward(request, response);

        } catch (ClassNotFoundException | SQLException e) {
            throw new ServletException(
                    "Unable to search profiles.", e);
        }
    }
}
