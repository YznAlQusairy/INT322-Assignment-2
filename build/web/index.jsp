<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:choose>
    <c:when test="${sessionScope.authenticatedRole eq 'STAFF'}">
        <c:redirect url="${pageContext.request.contextPath}/StaffPortal" />
    </c:when>
    <c:when test="${sessionScope.authenticatedRole eq 'PATIENT'}">
        <c:redirect url="${pageContext.request.contextPath}/PatientDashboard" />
    </c:when>
    <c:otherwise>
        <c:redirect url="${pageContext.request.contextPath}/login.jsp" />
    </c:otherwise>
</c:choose>
