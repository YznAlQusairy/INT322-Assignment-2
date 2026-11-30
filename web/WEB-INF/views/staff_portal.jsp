<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Staff Portal | Health Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/custom.css">
</head>
<body>
<header class="topbar">
    <div>
        <span class="eyebrow">AJMAN UNIVERSITY</span>
        <strong>Campus Health Portal</strong>
    </div>
    <div class="topbar-actions">
        <span class="welcome">Staff: <c:out value="${sessionScope.authenticatedFullName}" /></span>
        <form action="${pageContext.request.contextPath}/LogoutServlet" method="post">
            <button type="submit" class="button button-light">Sign out</button>
        </form>
    </div>
</header>

<main class="page-shell">
    <section class="page-heading">
        <div>
            <p class="eyebrow">MEDICAL STAFF AREA</p>
            <h1>Appointment queue</h1>
            <p class="muted">Review patient requests and update their appointment status.</p>
        </div>
        <span class="user-chip">STAFF ACCESS</span>
    </section>

    <c:if test="${param.updated == '1'}">
        <div class="alert alert-success">Appointment status updated successfully.</div>
    </c:if>
    <c:if test="${param.error == 'invalid' or param.error == 'notfound'}">
        <div class="alert alert-error">The appointment update was invalid or the appointment could not be found.</div>
    </c:if>
    <c:if test="${param.error == 'server' or databaseError}">
        <div class="alert alert-error">A database error occurred. Check the application and MySQL logs.</div>
    </c:if>

    <section class="panel">
        <div class="panel-heading">
            <div>
                <p class="eyebrow">ALL PATIENTS</p>
                <h2>Master patient queue</h2>
            </div>
            <span class="count-pill"><c:out value="${fn:length(appointments)}" /> appointments</span>
        </div>

        <c:choose>
            <c:when test="${empty appointments}">
                <div class="empty-state">
                    <h3>The queue is empty</h3>
                    <p>New patient requests will appear here.</p>
                </div>
            </c:when>
            <c:otherwise>
                <div class="table-wrap">
                    <table class="staff-table">
                        <thead>
                        <tr>
                            <th>ID</th>
                            <th>Patient</th>
                            <th>Date</th>
                            <th>Department</th>
                            <th>Symptoms / reason</th>
                            <th>Current status</th>
                            <th>Update</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="app" items="${appointments}">
                            <tr>
                                <td><c:out value="${app.appointmentId}" /></td>
                                <td><c:out value="${app.patientUsername}" /></td>
                                <td><c:out value="${app.appointmentDate}" /></td>
                                <td><c:out value="${app.department}" /></td>
                                <td class="symptom-cell"><c:out value="${app.symptoms}" /></td>
                                <td>
                                    <c:choose>
                                        <c:when test="${app.status eq 'PENDING'}"><span class="status-badge status-pending">PENDING</span></c:when>
                                        <c:when test="${app.status eq 'CONFIRMED'}"><span class="status-badge status-confirmed">CONFIRMED</span></c:when>
                                        <c:when test="${app.status eq 'COMPLETED'}"><span class="status-badge status-completed">COMPLETED</span></c:when>
                                        <c:otherwise><span class="status-badge"><c:out value="${app.status}" /></span></c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <form action="${pageContext.request.contextPath}/UpdateAppointmentServlet" method="post" class="inline-form">
                                        <input type="hidden" name="appointmentId" value="${app.appointmentId}">
                                        <select name="status" aria-label="New status for appointment" required>
                                            <option value="PENDING" <c:if test="${app.status eq 'PENDING'}">selected</c:if>>Pending</option>
                                            <option value="CONFIRMED" <c:if test="${app.status eq 'CONFIRMED'}">selected</c:if>>Confirmed</option>
                                            <option value="COMPLETED" <c:if test="${app.status eq 'COMPLETED'}">selected</c:if>>Completed</option>
                                        </select>
                                        <button type="submit" class="button button-small button-primary">Save</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:otherwise>
        </c:choose>
    </section>
</main>
    <script src="${pageContext.request.contextPath}/assets/js/app.js"></script>
</body>
</html>
