<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Login – ConnectSphere"/>
<jsp:include page="../layout/header.jsp"/>

<div class="container my-5">
    <div class="row justify-content-center align-items-center">
        <div class="col-md-5">
            <div class="text-center mb-4">
                <i class="bi bi-globe2 text-primary display-3"></i>
                <h2 class="fw-bold text-light mt-2">ConnectSphere</h2>
                <p class="text-muted">Enterprise Social Media Platform</p>
            </div>

            <div class="cs-card p-4 shadow-md">
                <h4 class="fw-bold mb-3 text-center">Sign In</h4>

                <c:if test="${not empty errorMessage}">
                    <div class="alert alert-danger alert-dismissible fade show" role="alert">
                        <i class="bi bi-exclamation-triangle-fill me-2"></i>${errorMessage}
                        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                    </div>
                </c:if>

                <c:if test="${not empty successMessage}">
                    <div class="alert alert-success alert-dismissible fade show" role="alert">
                        <i class="bi bi-check-circle-fill me-2"></i>${successMessage}
                        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                    </div>
                </c:if>

                <form action="<c:url value='/login'/>" method="POST">
                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>

                    <div class="mb-3">
                        <label for="usernameOrEmail" class="form-label fw-semibold">Username or Email</label>
                        <div class="input-group">
                            <span class="input-group-text"><i class="bi bi-person"></i></span>
                            <input type="text" class="form-control" id="usernameOrEmail" name="usernameOrEmail" placeholder="Enter username or email" required autofocus>
                        </div>
                    </div>

                    <div class="mb-3">
                        <div class="d-flex justify-content-between align-items-center">
                            <label for="password" class="form-label fw-semibold mb-0">Password</label>
                            <a href="<c:url value='/forgot-password'/>" class="small text-primary text-decoration-none">Forgot password?</a>
                        </div>
                        <div class="input-group mt-1">
                            <span class="input-group-text"><i class="bi bi-lock"></i></span>
                            <input type="password" class="form-control" id="password" name="password" placeholder="Enter password" required>
                        </div>
                    </div>

                    <button type="submit" class="btn btn-primary w-100 py-2 fw-semibold mt-2">Sign In</button>
                </form>

                <div class="text-center mt-4 border-top pt-3">
                    <p class="small text-muted mb-0">Don't have an account? <a href="<c:url value='/register'/>" class="fw-bold text-primary text-decoration-none">Create Account</a></p>
                </div>
            </div>

            <div class="text-center mt-3 text-muted small">
                Demo User: <strong>john_doe</strong> / <strong>password123</strong><br>
                Demo Admin: <strong>admin</strong> / <strong>password123</strong>
            </div>
        </div>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>
