<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>go back to home</title>
</head>
<body>
<% response.sendRedirect(request.getContextPath() + "/HomeServlet"); %>
</body>
</html>