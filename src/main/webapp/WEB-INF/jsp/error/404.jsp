<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Page Not Found (404) – ConnectSphere"/>
<jsp:include page="../layout/header.jsp"/>

<div class="container my-5 text-center">
    <div class="cs-card p-5 max-w-500 mx-auto shadow-md">
        <i class="bi bi-compass display-1 text-warning mb-3"></i>
        <h2 class="fw-bold">404 - Page Not Found</h2>
        <p class="text-muted mt-2">${errorMessage != null ? errorMessage : 'The requested page or resource could not be located on the platform.'}</p>
        <a href="<c:url value='/feed'/>" class="btn btn-primary rounded-pill px-4 mt-3 fw-semibold"><i class="bi bi-house me-2"></i>Back to Home Feed</a>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>
