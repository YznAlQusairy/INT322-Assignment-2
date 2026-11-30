<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Health Portal | Sign in</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/custom.css">
</head>
<body class="login-page">
<main class="login-card">
    <div class="brand-mark">AU</div>
    <p class="eyebrow">AJMAN UNIVERSITY</p>
    <h1>Campus Health Portal</h1>
    <p class="muted">Sign in to manage appointments and medical visits.</p>

    <c:if test="${param.error == 'invalid'}">
        <div class="alert alert-error">The username or password is incorrect.</div>
    </c:if>
    <c:if test="${param.error == 'auth'}">
        <div class="alert alert-warning">Please sign in before opening that page.</div>
    </c:if>
    <c:if test="${param.error == 'server'}">
        <div class="alert alert-error">The portal could not complete sign-in. Check the database connection.</div>
    </c:if>
    <c:if test="${param.logout == '1'}">
        <div class="alert alert-success">You have been signed out successfully.</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/LoginServlet" method="post" class="form-stack">
        <label for="username">Username</label>
        <input id="username" name="username" type="text" maxlength="50" autocomplete="username" required>

        <label for="password">Password</label>
        <input id="password" name="password" type="password" autocomplete="current-password" required>

        <button type="submit" class="button button-primary button-full">Sign in</button>
    </form>
</main>
    <script src="${pageContext.request.contextPath}/assets/js/app.js"></script>
</body>
</html>
