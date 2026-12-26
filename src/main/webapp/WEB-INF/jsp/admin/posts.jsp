<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Post Moderation – ConnectSphere Admin"/>
<jsp:include page="../layout/header.jsp"/>
<jsp:include page="../layout/navbar.jsp"/>

<div class="container my-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h4 class="fw-bold mb-0"><i class="bi bi-journal-x text-danger me-2"></i>Post Moderation</h4>
        <a href="<c:url value='/admin/dashboard'/>" class="btn btn-sm btn-outline-secondary"><i class="bi bi-arrow-left me-1"></i>Back to Dashboard</a>
    </div>

    <div class="row justify-content-center">
        <div class="col-lg-8">
            <c:forEach var="post" items="${postsPage.content}">
                <c:set var="post" value="${post}" scope="request"/>
                <jsp:include page="../feed/post-card.jsp"/>
            </c:forEach>
        </div>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>
