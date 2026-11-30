<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<% response.setStatus(403); %>
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><title>403 | Health Portal</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/custom.css"></head>
<body><main class="page-shell"><section class="panel"><p class="eyebrow">ACCESS DENIED</p><h1>403 Forbidden</h1>
<p>You do not have permission to access this page.</p><a class="button button-primary" href="${pageContext.request.contextPath}/index.jsp">Return to portal</a>
</section></main></body></html>
