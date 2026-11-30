<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Patient Dashboard | Health Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/custom.css">
</head>
<body>
<header class="topbar">
    <div>
        <span class="eyebrow">AJMAN UNIVERSITY</span>
        <strong>Campus Health Portal</strong>
    </div>
    <div class="topbar-actions">
        <span class="welcome">Welcome, <c:out value="${sessionScope.authenticatedFullName}" /></span>
        <form action="${pageContext.request.contextPath}/LogoutServlet" method="post">
            <button type="submit" class="button button-light">Sign out</button>
        </form>
    </div>
</header>

<main class="page-shell">
    <section class="page-heading">
        <div>
            <p class="eyebrow">PATIENT AREA</p>
            <h1>My health appointments</h1>
            <p class="muted">Request a visit and follow the status of your appointments.</p>
        </div>
        <span class="user-chip"><c:out value="${sessionScope.authenticatedUser}" /></span>
    </section>

    <c:if test="${param.created == '1'}">
        <div class="alert alert-success">Your appointment request was submitted successfully.</div>
    </c:if>
    <c:if test="${param.error == 'invalid'}">
        <div class="alert alert-error">Please select a valid department and complete all fields. Symptoms must be 5–1000 characters.</div>
    </c:if>
    <c:if test="${param.error == 'date'}">
        <div class="alert alert-error">Choose a valid appointment date that is today or later.</div>
    </c:if>
    <c:if test="${param.error == 'server' or databaseError}">
        <div class="alert alert-error">A database error occurred. Check the application and MySQL logs.</div>
    </c:if>

    <div class="content-grid">
        <section class="panel">
            <div class="panel-heading">
                <div>
                    <p class="eyebrow">NEW REQUEST</p>
                    <h2>Book an appointment</h2>
                </div>
            </div>
            <form action="${pageContext.request.contextPath}/AppointmentServlet" method="post" class="form-stack">
                <label for="department">Medical department</label>
                <select id="department" name="department" required>
                    <option value="">Select a department</option>
                    <option value="General Medicine">General Medicine</option>
                    <option value="Dentistry">Dentistry</option>
                    <option value="Dermatology">Dermatology</option>
                    <option value="Pediatrics">Pediatrics</option>
                    <option value="Ophthalmology">Ophthalmology</option>
                </select>

                <label for="appointmentDate">Preferred date</label>
                <input id="appointmentDate" name="appointmentDate" type="date" min="<%= java.time.LocalDate.now() %>" required>

                <label for="symptoms">Symptoms / reason for visit</label>
                <textarea id="symptoms" name="symptoms" rows="5" minlength="5" maxlength="1000"
                          placeholder="Briefly describe the reason for your visit" required></textarea>

                <button type="submit" class="button button-primary">Submit appointment request</button>
            </form>
        </section>

        <section class="panel history-panel">
            <div class="panel-heading">
                <div>
                    <p class="eyebrow">YOUR RECORD</p>
                    <h2>Appointment history</h2>
                </div>
                <span class="count-pill"><c:out value="${fn:length(appointments)}" /> total</span>
            </div>

            <c:choose>
                <c:when test="${empty appointments}">
                    <div class="empty-state">
                        <h3>No appointments yet</h3>
                        <p>Your appointment requests will appear here.</p>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="table-wrap">
                        <table>
                            <thead>
                            <tr>
                                <th>Date</th>
                                <th>Department</th>
                                <th>Reason</th>
                                <th>Status</th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:forEach var="app" items="${appointments}">
                                <tr>
                                    <td><c:out value="${app.appointmentDate}" /></td>
                                    <td><c:out value="${app.department}" /></td>
                                    <td class="symptom-cell"><c:out value="${app.symptoms}" /></td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${app.status eq 'PENDING'}">
                                                <span class="status-badge status-pending">PENDING</span>
                                            </c:when>
                                            <c:when test="${app.status eq 'CONFIRMED'}">
                                                <span class="status-badge status-confirmed">CONFIRMED</span>
                                            </c:when>
                                            <c:when test="${app.status eq 'COMPLETED'}">
                                                <span class="status-badge status-completed">COMPLETED</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="status-badge"><c:out value="${app.status}" /></span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:otherwise>
            </c:choose>
        </section>
    </div>
</main>
    <script src="${pageContext.request.contextPath}/assets/js/app.js"></script>
</body>
</html>
