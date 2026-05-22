<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Hệ Thống Quản Lý Thống Kê Tốt Nghiệp</title>
    <style>
        body {
            font-family: 'Segoe UI', Arial, sans-serif;
            background-color: #f4f6f9;
            margin: 0;
            padding: 50px;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 80vh;
        }
        .menu-container {
            background: #ffffff;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 4px 20px rgba(0,0,0,0.08);
            text-align: center;
            max-width: 500px;
            width: 100%;
        }
        h1 {
            color: #1a73e8;
            margin-bottom: 10px;
            font-size: 24px;
        }
        p.subtitle {
            color: #5f6368;
            margin-bottom: 30px;
            font-size: 14px;
        }
        .menu-list {
            display: flex;
            flex-direction: column;
            gap: 15px;
        }
        .menu-item {
            display: block;
            padding: 15px;
            background: #f8f9fa;
            color: #3c4043;
            text-decoration: none;
            font-weight: bold;
            border-radius: 8px;
            border: 1px solid #dadce0;
            transition: all 0.2s ease;
        }
        .menu-item:hover {
            background: #e8f0fe;
            color: #1a73e8;
            border-color: #1a73e8;
            transform: translateY(-2px);
        }
        .footer {
            margin-top: 30px;
            font-size: 12px;
            color: #9aa0a6;
        }
    </style>
</head>
<body>

<div class="menu-container">
    <h1>HỆ THỐNG QUẢN LÝ TỐT NGHIỆP</h1>
    <p class="subtitle">Bộ Giáo Dục và Đào Tạo - Hệ thống báo cáo việc làm</p>

    <div class="menu-list">
        <a href="${pageContext.request.contextPath}/student/add" class="menu-item">
             Yêu cầu 2: Form Khai Báo Tốt Nghiệp
        </a>

        <a href="${pageContext.request.contextPath}/student/search-basic" class="menu-item">
             Yêu cầu 3.1: Tìm Kiếm Sinh Viên (Cơ Bản)
        </a>

        <a href="${pageContext.request.contextPath}/student/search-job" class="menu-item">
             Yêu cầu 3.2: Thống Kê Tốt Nghiệp & Việc Làm
        </a>
    </div>

    <div class="footer">
        © 2026 Bản quyền thuộc về Hệ thống Quản lý Đào tạo nâng cao
    </div>
</div>

</body>
</html>