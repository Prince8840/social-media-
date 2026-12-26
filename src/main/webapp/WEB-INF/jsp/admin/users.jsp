<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="User Management – ConnectSphere Admin"/>
<jsp:include page="../layout/header.jsp"/>
<jsp:include page="../layout/navbar.jsp"/>

<div class="container my-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h4 class="fw-bold mb-0"><i class="bi bi-people-fill text-primary me-2"></i>User Management</h4>
        <a href="<c:url value='/admin/dashboard'/>" class="btn btn-sm btn-outline-secondary"><i class="bi bi-arrow-left me-1"></i>Back to Dashboard</a>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success alert-dismissible fade show" role="alert">
            ${successMessage}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    </c:if>

    <div class="cs-card p-3 shadow-sm">
        <div class="table-responsive">
            <table class="table table-hover align-middle mb-0">
                <thead class="table-light">
                    <tr>
                        <th>ID</th>
                        <th>User</th>
                        <th>Email</th>
                        <th>Roles</th>
                        <th>Status</th>
                        <th>Lock State</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="u" items="${usersPage.content}">
                        <tr>
                            <td>${u.id}</td>
                            <td>
                                <a href="<c:url value='/profile/${u.username}'/>" class="fw-bold text-light text-decoration-none">
                                    ${u.fullName}
                                </a>
                                <div class="text-muted extra-small">@${u.username}</div>
                            </td>
                            <td>${u.email}</td>
                            <td><span class="badge bg-secondary">${u.roles}</span></td>
                            <td>
                                <span class="badge ${u.enabled ? 'bg-success' : 'bg-danger'}">
                                    ${u.enabled ? 'Active' : 'Disabled'}
                                </span>
                            </td>
                            <td>
                                <span class="badge ${u.accountNonLocked ? 'bg-info' : 'bg-warning'}">
                                    ${u.accountNonLocked ? 'Unlocked' : 'Locked'}
                                </span>
                            </td>
                            <td>
                                <div class="btn-group btn-group-sm">
                                    <form action="<c:url value='/admin/users/${u.id}/toggle-status'/>" method="POST" class="d-inline">
                                        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                        <button type="submit" class="btn btn-outline-secondary me-1" title="Toggle Enable Status">
                                            <i class="bi bi-power"></i>
                                        </button>
                                    </form>
                                    <form action="<c:url value='/admin/users/${u.id}/toggle-lock'/>" method="POST" class="d-inline">
                                        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                        <button type="submit" class="btn btn-outline-warning me-1" title="Toggle Lock State">
                                            <i class="bi ${u.accountNonLocked ? 'bi-lock-fill' : 'bi-unlock-fill'}"></i>
                                        </button>
                                    </form>
                                    <form action="<c:url value='/admin/users/${u.id}/delete'/>" method="POST" class="d-inline" onsubmit="return confirm('Permanently delete this user?');">
                                        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                        <button type="submit" class="btn btn-outline-danger" title="Delete User">
                                            <i class="bi bi-trash"></i>
                                        </button>
                                    </form>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>
