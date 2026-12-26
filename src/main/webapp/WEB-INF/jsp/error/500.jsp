<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Internal System Error (500) – ConnectSphere"/>
<jsp:include page="../layout/header.jsp"/>

<div class="container my-5 text-center">
    <div class="cs-card p-5 max-w-500 mx-auto shadow-md">
        <i class="bi bi-exclamation-octagon-fill display-1 text-danger mb-3"></i>
        <h2 class="fw-bold">500 - Internal System Error</h2>
        <p class="text-muted mt-2">${errorMessage != null ? errorMessage : 'An unexpected error occurred while processing your request.'}</p>
        <a href="<c:url value='/feed'/>" class="btn btn-primary rounded-pill px-4 mt-3 fw-semibold"><i class="bi bi-arrow-counterclockwise me-2"></i>Return to Application Feed</a>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>
