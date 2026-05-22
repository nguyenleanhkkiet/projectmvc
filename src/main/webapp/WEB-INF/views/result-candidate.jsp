<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Kết Quả Xử Lý Dữ Liệu</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f4f6f9;
            margin: 0;
            padding: 40px;
        }
        .dashboard {
            max-width: 900px;
            margin: 0 auto;
            background: #ffffff;
            padding: 35px;
            border-radius: 12px;
            box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
        }
        h2 {
            color: #2c3e50;
            border-bottom: 2px solid #ecf0f1;
            padding-bottom: 15px;
            margin-top: 0;
        }
        .summary-box {
            display: flex;
            gap: 20px;
            margin-bottom: 30px;
        }
        .card {
            flex: 1;
            padding: 20px;
            border-radius: 8px;
            color: white;
            font-weight: bold;
        }
        .card-total { background-color: #34495e; }
        .card-success { background-color: #2ecc71; }
        .card-error { background-color: #e74c3c; }
        .card-num {
            font-size: 28px;
            display: block;
            margin-top: 5px;
        }
        .error-section h3 {
            color: #c0392b;
            margin-bottom: 15px;
        }
        .error-table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 10px;
        }
        .error-table th {
            background-color: #eaedd0;
            color: #c0392b;
            text-align: left;
            padding: 12px;
            border: 1px solid #e74c3c;
        }
        .error-table td {
            padding: 12px;
            border: 1px solid #f9d6d6;
            background-color: #fff9f9;
            color: #c0392b;
            font-size: 14px;
        }
        .error-table tr:nth-child(even) td {
            background-color: #fdeaea;
        }
        .success-alert {
            background-color: #edfbf2;
            color: #1e7e34;
            padding: 15px;
            border-radius: 6px;
            border-left: 5px solid #2ecc71;
            margin-bottom: 20px;
        }
        .btn-back {
            display: inline-block;
            margin-top: 25px;
            text-decoration: none;
            background-color: #3498db;
            color: white;
            padding: 10px 20px;
            border-radius: 4px;
            font-weight: bold;
        }
        .btn-back:hover { background-color: #2980b9; }
    </style>
</head>
<body>

<div class="dashboard">
    <h2>Báo Cáo Kết Quả Nạp Dữ Liệu</h2>

    <div class="summary-box">
        <div class="card card-total">
            Tổng số dòng xử lý
            <span class="card-num">${totalLines}</span>
        </div>
        <div class="card card-success">
            Dòng hợp lệ (Đã vào DB)
            <span class="card-num">${successCount}</span>
        </div>
        <div class="card card-error">
            Số lỗi phát hiện
            <span class="card-num">${errors.size()}</span>
        </div>
    </div>

    <c:if test="${empty errors}">
        <div class="success-alert">
             Chúc mừng! Toàn bộ dòng dữ liệu trong file đều hợp lệ và đã được lưu trữ thành công vào cơ sở dữ liệu 'employee'!
        </div>
    </c:if>

    <c:if test="${not empty errors}">
        <div class="error-section">
            <h3>Danh Sách Chi Tiết Các Lỗi Định Dạng Dữ Liệu</h3>
            <table class="error-table">
                <thead>
                    <tr>
                        <th style="width: 15%;">Danh Mục</th>
                        <th>Chi Tiết Chi Tiết Thông Báo Lỗi Từ Hệ Thống</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="err" items="${errors}">
                        <tr>
                            <td><strong>Cảnh Báo</strong></td>
                            <td><c:out value="${err}"/></td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </c:if>

    <a href="${pageContext.request.contextPath}/candidate/upload" class="btn-back">← Quay lại Tải File</a>
</div>

</body>
</html>