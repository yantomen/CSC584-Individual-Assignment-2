<
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.profile.controller.ProfileBean"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>View All Profiles</title>
    <link rel="stylesheet" href="style.css">

    <style>
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }

        th, td {
            border: 1px solid #ddd;
            padding: 12px;
            text-align: left;
        }

        th {
            background-color: #2563eb;
            color: white;
        }

        tr:nth-child(even) {
            background-color: #f2f2f2;
        }

        .table-container {
            overflow-x: auto;
        }
    </style>
</head>

<body>
    <div class="container">

        <h1>Profile Management System</h1>
        <p class="subtitle">List of Registered Profiles</p>
        <form action="SearchProfileServlet" method="get">
    <input type="text"
           name="keyword"
           placeholder="Search by Student ID or Name"
           required>

    <button type="submit">Search Profile</button>
</form>

<br>

<a href="ViewProfilesServlet" class="back-link">
    View All Profiles
</a>

        <div class="table-container">
            <table>
                <tr>
                    <th>Student ID</th>
                    <th>Name</th>
                    <th>Programme</th>
                    <th>Email</th>
                    <th>Hobbies</th>
                    <th>Introduction</th>
                </tr>

                <%
                    List<ProfileBean> profiles =
                        (List<ProfileBean>) request.getAttribute("profiles");

                    if (profiles != null && !profiles.isEmpty()) {
                        for (ProfileBean p : profiles) {
                %>

                <tr>
                    <td><%= p.getStudentID() %></td>
                    <td><%= p.getName() %></td>
                    <td><%= p.getProgramme() %></td>
                    <td><%= p.getEmail() %></td>
                    <td><%= p.getHobbies() %></td>
                    <td><%= p.getIntroduction() %></td>
                </tr>

                <%
                        }
                    } else {
                %>

                <tr>
                    <td colspan="6">No profiles found.</td>
                </tr>

                <%
                    }
                %>
            </table>
        </div>

        <br>
        <a href="profile.html" class="back-link">
            Back to Profile Form
        </a>

    </div>
</body>
</html>
