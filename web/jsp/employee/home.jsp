<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Post" %>

<html>
<head>
    <title>Employee Home</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f9f9f9;
            margin: 0;
            padding: 20px;
        }

        h2 {
            text-align: center;
            color: #333;
        }

        .posts-table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
            background-color: #fff;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }

        .posts-table th, .posts-table td {
            padding: 12px 15px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }

        .posts-table th {
            background-color: #007BFF;
            color: white;
            text-transform: uppercase;
            font-size: 14px;
        }

        .posts-table tr:hover {
            background-color: #f1f1f1;
        }

        .thumbnail-img {
            width: 100px;
            height: auto;
            border-radius: 5px;
        }

        .no-posts {
            text-align: center;
            color: #666;
            margin-top: 50px;
            font-size: 18px;
        }

        @media (max-width: 768px) {
            .posts-table, .posts-table th, .posts-table td {
                display: block;
            }
            .posts-table th {
                display: none;
            }
            .posts-table td {
                padding: 10px;
                border: none;
                border-bottom: 1px solid #ddd;
                position: relative;
                padding-left: 50%;
            }
            .posts-table td::before {
                content: attr(data-label);
                position: absolute;
                left: 15px;
                font-weight: bold;
            }
        }
    </style>
</head>
<body>
<h2>Danh sách bài đã đăng</h2>

<%
    List<Post> posts = (List<Post>) request.getAttribute("posts");
    if (posts == null || posts.isEmpty()) {
%>
    <p class="no-posts">Chưa có bài đăng nào.</p>
<%
    } else {
%>
    <table class="posts-table">
        <tr>
            <th>ID</th>
            <th>Thumbnail</th>
            <th>Mô tả</th>
            <th>Job</th>
            <th>Category</th>
            <th>Update Date</th>
            <th>Status</th>
        </tr>
<%
        for (Post post : posts) {
%>
        <tr>
            <td data-label="ID"><%= post.getId() %></td>
            <td data-label="Thumbnail">
                <img src="<%= post.getThumbnail() %>" class="thumbnail-img">
            </td>
            <td data-label="Mô tả"><%= post.getDescription() %></td>
            <td data-label="Job"><%= post.getJob().getTitle() %></td>
            <td data-label="Category">
                <%= post.getCategory() != null ? post.getCategory().getName() : "Chưa có" %>
            </td>
            <td data-label="Update Date"><%= post.getUpdateDate() %></td>
            <td data-label="Status"><%= post.getStatus() %></td>
        </tr>
<%
        }
%>
    </table>
<%
    }
%>
</body>
</html>
