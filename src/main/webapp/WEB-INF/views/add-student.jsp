<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Khai Báo Tốt Nghiệp</title>
    <style>
        body {
            font-family: 'Segoe UI', Arial, sans-serif;
            background-color: #f0f2f5;
            margin: 0;
            padding: 30px;
        }
        .form-container {
            max-width: 650px;
            margin: 0 auto;
            background: #ffffff;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.05);
        }
        h2 {
            color: #1a73e8;
            text-align: center;
            margin-bottom: 25px;
            border-bottom: 2px solid #e8f0fe;
            padding-bottom: 10px;
        }
        .form-group {
            margin-bottom: 18px;
        }
        .form-group label {
            display: block;
            font-weight: bold;
            margin-bottom: 6px;
            color: #3c4043;
        }
        .form-group label .required {
            color: red;
        }
        .form-control {
            width: 100%;
            padding: 10px;
            border: 1px solid #dadce0;
            border-radius: 5px;
            box-sizing: border-box;
            font-size: 14px;
        }
        .form-control:focus {
            border-color: #1a73e8;
            outline: none;
        }
        .btn-submit {
            background-color: #1a73e8;
            color: white;
            border: none;
            padding: 12px 20px;
            font-size: 16px;
            font-weight: bold;
            border-radius: 5px;
            cursor: pointer;
            width: 100%;
            margin-top: 10px;
        }
        .btn-submit:hover {
            background-color: #1557b0;
        }
        .alert {
            padding: 12px;
            border-radius: 5px;
            margin-bottom: 20px;
            font-size: 14px;
        }
        .alert-danger {
            background-color: #fce8e6;
            color: #c5221f;
            border: 1px solid #fad2cf;
        }
        .alert-success {
            background-color: #e6f4ea;
            color: #137333;
            border: 1px solid #ceead6;
        }
    </style>
</head>
<body>

<div class="form-container">
    <h2>Khai Báo Thông Tin Tốt Nghiệp</h2>

    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <c:if test="${not empty message}">
        <div class="alert alert-success">${message}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/student/save" method="post">

        <h3>I. Thông tin sinh viên</h3>
        <div class="form-group">
            <label>Số CMND <span class="required">(*)</span></label>
            <input type="text" name="soCMND" class="form-control" value="${param.soCMND}"/>
        </div>
        <div class="form-group">
            <label>Họ và Tên</label>
            <input type="text" name="hoTen" class="form-control" value="${param.hoTen}"/>
        </div>
        <div class="form-group">
            <label>Email</label>
            <input type="text" name="email" class="form-control" value="${param.email}"/>
        </div>
        <div class="form-group">
            <label>Số Điện Thoại</label>
            <input type="text" name="soDT" class="form-control" value="${param.soDT}"/>
        </div>
        <div class="form-group">
            <label>Địa Chỉ Liên Hệ</label>
            <input type="text" name="diaChi" class="form-control" value="${param.diaChi}"/>
        </div>

        <h3>II. Thông tin tốt nghiệp</h3>
        <div class="form-group">
            <label>Trường Tốt Nghiệp <span class="required">(*)</span></label>
            <select name="maTruong" class="form-control">
                <option value="">-- Chọn Trường học --</option>
                <c:forEach var="truong" items="${listTruong}">
                    <option value="${truong.maTruong}" ${param.maTruong == truong.maTruong ? 'selected' : ''}>
                        ${truong.tenTruong} (${truong.diaChi})
                    </option>
                </c:forEach>
            </select>
        </div>

        <div class="form-group">
            <label>Ngành Tốt Nghiệp <span class="required">(*)</span></label>
            <select name="maNganh" class="form-control">
                <option value="">-- Chọn Ngành đào tạo --</option>
                <c:forEach var="nganh" items="${listNganh}">
                    <option value="${nganh.maNganh}" ${param.maNganh == nganh.maNganh ? 'selected' : ''}>
                        ${nganh.tenNganh}
                    </option>
                </c:forEach>
            </select>
        </div>

        <div class="form-group">
            <label>Ngày Tốt Nghiệp <span class="required">(*)</span></label>
            <input type="date" name="ngayTN" class="form-control" value="${param.ngayTN}"/>
            <small style="color: #5f6368;">Định dạng chuẩn hệ thống: Năm-Tháng-Ngày</small>
        </div>

        <div class="form-group">
            <label>Xếp Loại Tốt Nghiệp</label>
            <select name="xepLoai" class="form-control">
                <option value="Xuất Sắc">Xuất Sắc</option>
                <option value="Giỏi">Giỏi</option>
                <option value="Khá">Khá</option>
                <option value="Trung Bình">Trung Bình</option>
            </select>
        </div>

        <button type="submit" class="btn-submit">Gửi Khai Báo Hệ Thống</button>
    </form>
</div>

</body>
</html>