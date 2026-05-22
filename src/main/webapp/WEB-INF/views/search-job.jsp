<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Thống Kê Việc Làm</title>
    <style>
        body { font-family: 'Segoe UI', Arial, sans-serif; background: #f0f2f5; padding: 30px; }
        .container { max-width: 1000px; margin: 0 auto; background: white; padding: 25px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.05); }
        h2 { color: #e8711a; margin-bottom: 20px; }
        .search-box { display: flex; gap: 10px; margin-bottom: 25px; }
        .form-control { flex: 1; padding: 10px; border: 1px solid #dadce0; border-radius: 4px; font-size: 14px; }
        .btn { background: #e8711a; color: white; border: none; padding: 10px 20px; border-radius: 4px; cursor: pointer; font-weight: bold; }
        .btn:hover { background: #b85410; }
        table { width: 100%; border-collapse: collapse; margin-top: 15px; }
        th, td { border: 1px solid #dee2e6; padding: 12px; text-align: left; font-size: 13px; }
        th { background-color: #fff3e0; color: #e65100; }
        tr:nth-child(even) { background-color: #fffbf7; }
        .no-result { text-align: center; color: #70757a; padding: 20px; }
    </style>
</head>
<body>
<div class="container">
    <h2>Thống Kê Tốt Nghiệp và Việc Làm</h2>
    <form action="${pageContext.request.contextPath}/student/search-job" method="get" class="search-box">
        <input type="text" name="keyword" class="form-control" placeholder="Nhập tên sinh viên hoặc tên công ty làm việc..." value="${keyword}">
        <button type="submit" class="btn">Tìm Kiếm Hệ Thống</button>
    </form>

    <c:if test="${not empty keyword}">
        <h3>Kết quả tra cứu cho: "${keyword}"</h3>
        <c:choose>
            <c:when test="${not empty results}">
                <table>
                    <thead>
                        <tr>
                            <th>Số CMND</th>
                            <th>Họ Tên</th>
                            <th>Mã Ngành (TN)</th>
                            <th>Mã Trường (TN)</th>
                            <th>Mã Ngành (Cty)</th>
                            <th>Tên Công Ty</th>
                            <th>Thời Gian (Tháng)</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="dto" items="${results}">
                            <tr>
                                <td>${dto.soCMND}</td>
                                <td><strong>${dto.hoTen}</strong></td>
                                <td><span style="color: blue;">${dto.maNganhTN}</span></td>
                                <td>${dto.maTruongTN}</td>
                                <td><span style="color: green;">${dto.maNganhCongTy}</span></td>
                                <td>${dto.tenCongTy}</td>
                                <td>${dto.thoiGianLamViec > 0 ? dto.thoiGianLamViec : 'N/A'}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <div class="no-result">Không tìm thấy bản ghi thống kê nào phù hợp!</div>
            </c:otherwise>
        </c:choose>
    </c:if>
</div>
</body>
</html>