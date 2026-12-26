<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Forgot Password – ConnectSphere"/>
<jsp:include page="../layout/header.jsp"/>

<div class="container my-5">
    <div class="row justify-content-center">
        <div class="col-md-5">
            <div class="cs-card p-4 shadow-md">
                <h4 class="fw-bold mb-2 text-center">Reset Password</h4>
                <p class="text-muted small text-center mb-4">Enter your account email to receive reset instructions.</p>

                <c:if test="${not empty infoMessage}">
                    <div class="alert alert-info" role="alert">
                        <i class="bi bi-info-circle-fill me-2"></i>${infoMessage}
                    </div>
                </c:if>

                <form action="<c:url value='/forgot-password'/>" method="POST">
                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                    <div class="mb-3">
                        <label for="email" class="form-label fw-semibold">Registered Email</label>
                        <input type="email" id="email" name="email" class="form-control" placeholder="name@company.com" required>
                    </div>
                    <button type="submit" class="btn btn-primary w-100 py-2 fw-semibold">Send Instructions</button>
                </form>

                <div class="text-center mt-3">
                    <a href="<c:url value='/login'/>" class="small text-decoration-none"><i class="bi bi-arrow-left me-1"></i>Back to Sign In</a>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>
