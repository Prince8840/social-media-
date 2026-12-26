<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<c:set var="pageTitle" value="Edit Profile – ConnectSphere"/>
<jsp:include page="../layout/header.jsp"/>
<jsp:include page="../layout/navbar.jsp"/>

<div class="container my-4 max-w-700">
    <div class="cs-card p-4">
        <h4 class="fw-bold mb-4"><i class="bi bi-person-gear me-2"></i>Edit Profile Information</h4>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger">${errorMessage}</div>
        </c:if>

        <form:form action="/profile/edit" method="POST" modelAttribute="profileEditDto" enctype="multipart/form-data">
            <div class="row g-3 mb-3">
                <div class="col-md-6">
                    <label class="form-label fw-semibold">First Name</label>
                    <form:input path="firstName" class="form-control" required="required"/>
                    <form:errors path="firstName" cssClass="text-danger small"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Last Name</label>
                    <form:input path="lastName" class="form-control" required="required"/>
                    <form:errors path="lastName" cssClass="text-danger small"/>
                </div>
            </div>

            <div class="mb-3">
                <label class="form-label fw-semibold">Bio</label>
                <form:textarea path="bio" class="form-control" rows="3" placeholder="Tell us about yourself..."/>
                <form:errors path="bio" cssClass="text-danger small"/>
            </div>

            <div class="mb-3">
                <label class="form-label fw-semibold">Profile Picture</label>
                <input type="file" name="profileImage" accept="image/*" class="form-control">
                <div class="form-text">Allowed formats: JPG, PNG, GIF, WebP (Max 10MB)</div>
            </div>

            <div class="mb-4">
                <label class="form-label fw-semibold">Cover Photo</label>
                <input type="file" name="coverImage" accept="image/*" class="form-control">
                <div class="form-text">Allowed formats: JPG, PNG, GIF, WebP (Max 10MB)</div>
            </div>

            <button type="submit" class="btn btn-primary fw-semibold px-4 rounded-pill">Save Profile Changes</button>
        </form:form>

        <hr class="my-5">

        <h5 class="fw-bold mb-3"><i class="bi bi-shield-lock me-2"></i>Security & Password</h5>

        <c:if test="${not empty passwordError}">
            <div class="alert alert-danger">${passwordError}</div>
        </c:if>

        <form:form action="/profile/change-password" method="POST" modelAttribute="passwordChangeDto">
            <div class="mb-3">
                <label class="form-label fw-semibold">Current Password</label>
                <form:password path="currentPassword" class="form-control" required="required"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">New Password</label>
                <form:password path="newPassword" class="form-control" required="required"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Confirm New Password</label>
                <form:password path="confirmNewPassword" class="form-control" required="required"/>
            </div>
            <button type="submit" class="btn btn-warning fw-semibold px-4 rounded-pill">Update Password</button>
        </form:form>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>
