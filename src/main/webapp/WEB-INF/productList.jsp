<%--
  Created by IntelliJ IDEA.
  User: Dell
  Date: 08/04/2026
  Time: 8:19 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
    <head>
        <title>Danh sách sản phẩm</title>
        <style>
            body { font-family: Arial, sans-serif; margin: 20px; }
            .highlight { color: blue; font-weight: bold; }
        </style>
    </head>
    <body>
        <h1>Kết quả tìm kiếm thực đơn</h1>
        <p>Trạng thái: <span class="highlight">${msg}</span></p>

        <ul>
            <li>Loại thực đơn: <strong>${cate}</strong></li>
            <li>Số lượng hiển thị tối đa: <strong>${lim}</strong> món</li>
        </ul>
    </body>
</html>
