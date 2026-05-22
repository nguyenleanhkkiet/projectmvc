<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Tìm Kiếm Cơ Bản</title>
    <style>
        body { font-family: 'Segoe UI', Arial, sans-serif; background: #f0f2f5; padding: 30px; }
        .container { max-width: 900px; margin: 0 auto; background: white; padding: 25px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.05); }
        h2 { color: #1a73e8; margin-bottom: 20px; }
        .search-box { display: flex; gap: 10px; margin-bottom: 25px; }
        .form-control { flex: 1; padding: 10px; border: 1px solid #dadce0; border-radius: 4px; font-size: 14px; }
        .btn { background: #1a73e8; color: white; border: none; padding: 10px 20px; border-radius: 4px; cursor: pointer; font-weight: bold; }
        .btn:hover { background: #1557b0; }
        table { width: 100%; border-collapse: collapse; margin-top: 15px; }
        th, td { border: 1px solid #dee2e6; padding: 12px; text-align: left; font-size: 14px; }
        th { background-color: #f8f9fa; color: #495057; }
        tr:nth-child(even) { background-color: #fcfcfc; }
        .no-result { text-align: center; color: #70757a; padding: 20px; }
    </style>
</head>
<body>
<div class="container">
    <h2>Tra Cứu Thông Tin Cơ Bản Sinh Viên</h2>
    <form action="${pageContext.request.contextPath}/student/search-basic" method="get" class="search-box">
        <input type="text" name="keyword" class="form-control" placeholder="Nhập tên hoặc số CMND sinh viên..." value="${keyword}">
        <button type="submit" class="btn">Tìm Kiếm</button>
    </form>

    <c:if test="${not empty keyword}">
        <h3>Kết quả tra cứu cho: "${keyword}"</h3>
        <c:choose>
            <c:when test="${not empty results}">
                <table>
                    <thead>
                        <tr>
                            <th>Số CMND</th>
                            <th>Họ và Tên</th>
                            <th>Email</th>
                            <th>Số Điện Thoại</th>
                            <th>Địa Chỉ</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="sv" items="${results}">
                            <tr>
                                <td><strong>${sv.soCMND}</strong></td>
                                <td>${sv.hoTen}</td>
                                <td>${sv.email}</td>
                                <td>${sv.soDT}</td>
                                <td>${sv.diaChi}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <div class="no-result">Không tìm thấy sinh viên nào khớp với từ khóa trên!</div>
            </c:otherwise>
        </c:choose>
    </c:if>
</div>
</body>
</html>