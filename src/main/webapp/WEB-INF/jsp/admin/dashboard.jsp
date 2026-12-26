<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Admin Dashboard – ConnectSphere"/>
<jsp:include page="../layout/header.jsp"/>
<jsp:include page="../layout/navbar.jsp"/>

<div class="container my-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h3 class="fw-bold text-light mb-0"><i class="bi bi-speedometer2 text-danger me-2"></i>Admin Dashboard</h3>
        <div>
            <a href="<c:url value='/admin/users'/>" class="btn btn-outline-primary me-2"><i class="bi bi-people me-1"></i>Users</a>
            <a href="<c:url value='/admin/posts'/>" class="btn btn-outline-secondary me-2"><i class="bi bi-journal-text me-1"></i>Posts</a>
            <a href="<c:url value='/admin/audit-logs'/>" class="btn btn-outline-danger"><i class="bi bi-shield-check me-1"></i>Audit Logs</a>
        </div>
    </div>

    <!-- Analytics Stat Cards Grid -->
    <div class="row g-3 mb-4">
        <div class="col-md-4 col-lg-2">
            <div class="cs-card p-3 text-center border-start border-4 border-primary shadow-sm">
                <div class="text-muted small fw-semibold">TOTAL USERS</div>
                <div class="display-6 fw-bold text-primary mt-1">${stats.totalUsers}</div>
            </div>
        </div>
        <div class="col-md-4 col-lg-2">
            <div class="cs-card p-3 text-center border-start border-4 border-success shadow-sm">
                <div class="text-muted small fw-semibold">TOTAL POSTS</div>
                <div class="display-6 fw-bold text-success mt-1">${stats.totalPosts}</div>
            </div>
        </div>
        <div class="col-md-4 col-lg-2">
            <div class="cs-card p-3 text-center border-start border-4 border-info shadow-sm">
                <div class="text-muted small fw-semibold">COMMENTS</div>
                <div class="display-6 fw-bold text-info mt-1">${stats.totalComments}</div>
            </div>
        </div>
        <div class="col-md-4 col-lg-2">
            <div class="cs-card p-3 text-center border-start border-4 border-warning shadow-sm">
                <div class="text-muted small fw-semibold">TOTAL LIKES</div>
                <div class="display-6 fw-bold text-warning mt-1">${stats.totalLikes}</div>
            </div>
        </div>
        <div class="col-md-4 col-lg-2">
            <div class="cs-card p-3 text-center border-start border-4 border-purple shadow-sm">
                <div class="text-muted small fw-semibold">MESSAGES</div>
                <div class="display-6 fw-bold text-purple mt-1">${stats.totalMessages}</div>
            </div>
        </div>
        <div class="col-md-4 col-lg-2">
            <div class="cs-card p-3 text-center border-start border-4 border-danger shadow-sm">
                <div class="text-muted small fw-semibold">ACTIVE TODAY</div>
                <div class="display-6 fw-bold text-danger mt-1">${stats.activeUsersToday}</div>
            </div>
        </div>
    </div>

    <!-- System Health & Platform Management -->
    <div class="row">
        <div class="col-md-6 mb-4">
            <div class="cs-card p-4 h-100">
                <h5 class="fw-bold mb-3"><i class="bi bi-cpu me-2 text-primary"></i>System Architecture Status</h5>
                <ul class="list-group list-group-flush small">
                    <li class="list-group-item d-flex justify-content-between align-items-center">
                        Backend Framework <span class="badge bg-success">Spring Boot 3.3.2</span>
                    </li>
                    <li class="list-group-item d-flex justify-content-between align-items-center">
                        Java Version <span class="badge bg-primary">Java 21 LTS</span>
                    </li>
                    <li class="list-group-item d-flex justify-content-between align-items-center">
                        Database ORM <span class="badge bg-secondary">Hibernate 6 / JPA</span>
                    </li>
                    <li class="list-group-item d-flex justify-content-between align-items-center">
                        Security Layer <span class="badge bg-dark">Spring Security 6 (RBAC)</span>
                    </li>
                </ul>
            </div>
        </div>

        <div class="col-md-6 mb-4">
            <div class="cs-card p-4 h-100">
                <h5 class="fw-bold mb-3"><i class="bi bi-tools me-2 text-danger"></i>Quick Administrative Actions</h5>
                <div class="d-grid gap-2">
                    <a href="<c:url value='/admin/users'/>" class="btn btn-outline-primary text-start"><i class="bi bi-person-check me-2"></i>Manage Platform User Accounts</a>
                    <a href="<c:url value='/admin/posts'/>" class="btn btn-outline-secondary text-start"><i class="bi bi-shield-x me-2"></i>Moderate Platform Content & Posts</a>
                    <a href="<c:url value='/admin/audit-logs'/>" class="btn btn-outline-danger text-start"><i class="bi bi-journal-text me-2"></i>View Security Audit Logs</a>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>
