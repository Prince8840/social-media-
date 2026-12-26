<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<c:set var="pageTitle" value="Register – ConnectSphere"/>
<jsp:include page="../layout/header.jsp"/>

<div class="container my-5">
    <div class="row justify-content-center">
        <div class="col-md-6 col-lg-5">
            <div class="text-center mb-4">
                <i class="bi bi-globe2 text-primary display-4"></i>
                <h2 class="fw-bold text-light mt-2">Join ConnectSphere</h2>
                <p class="text-muted">Create your professional account</p>
            </div>

            <div class="cs-card p-4 shadow-md">
                <c:if test="${not empty errorMessage}">
                    <div class="alert alert-danger alert-dismissible fade show" role="alert">
                        <i class="bi bi-exclamation-triangle-fill me-2"></i>${errorMessage}
                        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                    </div>
                </c:if>

                <form:form action="/register" method="POST" modelAttribute="registerDto">
                    <div class="row g-2 mb-3">
                        <div class="col-6">
                            <label class="form-label fw-semibold">First Name</label>
                            <form:input path="firstName" class="form-control" placeholder="First Name"/>
                            <form:errors path="firstName" cssClass="text-danger small"/>
                        </div>
                        <div class="col-6">
                            <label class="form-label fw-semibold">Last Name</label>
                            <form:input path="lastName" class="form-control" placeholder="Last Name"/>
                            <form:errors path="lastName" cssClass="text-danger small"/>
                        </div>
                    </div>

                    <div class="mb-3">
                        <label class="form-label fw-semibold">Username</label>
                        <form:input path="username" class="form-control" placeholder="Choose a username"/>
                        <form:errors path="username" cssClass="text-danger small"/>
                    </div>

                    <div class="mb-3">
                        <label class="form-label fw-semibold">Email Address</label>
                        <form:input path="email" type="email" class="form-control" placeholder="name@company.com"/>
                        <form:errors path="email" cssClass="text-danger small"/>
                    </div>

                    <div class="mb-3">
                        <label class="form-label fw-semibold">Password</label>
                        <form:password path="password" class="form-control" placeholder="Minimum 6 characters"/>
                        <form:errors path="password" cssClass="text-danger small"/>
                    </div>

                    <div class="mb-3">
                        <label class="form-label fw-semibold">Confirm Password</label>
                        <form:password path="confirmPassword" class="form-control" placeholder="Repeat password"/>
                        <form:errors path="confirmPassword" cssClass="text-danger small"/>
                    </div>

                    <button type="submit" class="btn btn-primary w-100 py-2 fw-semibold mt-2">Create Account</button>
                </form:form>

                <div class="text-center mt-4 border-top pt-3">
                    <p class="small text-muted mb-0">Already have an account? <a href="<c:url value='/login'/>" class="fw-bold text-primary text-decoration-none">Sign In</a></p>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>
