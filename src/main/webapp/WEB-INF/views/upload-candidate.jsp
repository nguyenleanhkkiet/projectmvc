<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Hệ Thống Nhập Dữ Liệu Ứng Viên</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f4f6f9;
            margin: 0;
            padding: 40px;
            display: flex;
            justify-content: center;
        }
        .container {
            background: #ffffff;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
            width: 550px;
            text-align: center;
        }
        h2 {
            color: #2c3e50;
            margin-bottom: 10px;
        }
        p {
            color: #7f8c8d;
            font-size: 14px;
            margin-bottom: 30px;
        }
        .upload-box {
            border: 2px dashed #3498db;
            padding: 30px;
            border-radius: 8px;
            background-color: #fcfdfd;
            margin-bottom: 20px;
        }
        input[type="file"] {
            display: block;
            margin: 10px auto;
            color: #34495e;
        }
        button {
            background-color: #2ecc71;
            color: white;
            border: none;
            padding: 12px 30px;
            font-size: 16px;
            font-weight: bold;
            border-radius: 6px;
            cursor: pointer;
            transition: background 0.3s ease;
        }
        button:hover {
            background-color: #27ae60;
        }
        .error-msg {
            color: #e74c3c;
            background: #fdeaea;
            padding: 10px;
            border-radius: 4px;
            margin-bottom: 15px;
            font-size: 14px;
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Hệ Thống Xử Lý Ứng Viên</h2>
    <p>Vui lòng chọn tệp tin dữ liệu đầu vào (<code>input.txt</code>) để nạp vào hệ thống</p>

    <% if (request.getAttribute("message") != null) { %>
        <div class="error-msg"><%= request.getAttribute("message") %></div>
    <% } %>

    <form action="${pageContext.request.contextPath}/candidate/process" method="post" enctype="multipart/form-data">
        <div class="upload-box">
            <input type="file" name="file" accept=".txt" required />
        </div>
        <button type="submit">Xử Lý Hệ Thống</button>
    </form>
</div>

</body>
</html>