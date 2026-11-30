<%@ tag body-content="scriptless" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ attribute name="title" required="true" type="java.lang.String" %>
<!DOCTYPE html>
<html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title><c:out value="${title}" /></title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/custom.css"></head><body>
<jsp:doBody />
</body></html>
