<%@ tag body-content="empty" %>
<%@ attribute name="status" required="true" type="java.lang.String" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:choose>
    <c:when test="${status eq 'PENDING'}"><span class="status-badge status-pending">PENDING</span></c:when>
    <c:when test="${status eq 'CONFIRMED'}"><span class="status-badge status-confirmed">CONFIRMED</span></c:when>
    <c:when test="${status eq 'COMPLETED'}"><span class="status-badge status-completed">COMPLETED</span></c:when>
    <c:otherwise><span class="status-badge"><c:out value="${status}" /></span></c:otherwise>
</c:choose>
