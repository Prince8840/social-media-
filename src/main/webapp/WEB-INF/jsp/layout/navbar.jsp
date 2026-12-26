<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<nav class="navbar navbar-expand-lg navbar-custom sticky-top">
    <div class="container-fluid max-width-lg">
        <a class="navbar-brand d-flex align-items-center" href="<c:url value='/feed'/>">
            <i class="bi bi-globe2 text-primary fs-3 me-2"></i>
            <span class="navbar-brand-title">ConnectSphere</span>
        </a>

        <div class="d-flex align-items-center flex-grow-1 mx-lg-4 max-w-400">
            <form action="<c:url value='/search'/>" method="GET" class="w-100 position-relative">
                <i class="bi bi-search search-icon-pos"></i>
                <input type="text" name="q" value="${query}" class="form-control search-bar-input" placeholder="Search people or posts..." aria-label="Search">
            </form>
        </div>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarContent">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarContent">
            <ul class="navbar-nav ms-auto align-items-center mb-2 mb-lg-0">
                <li class="nav-item me-2">
                    <a class="nav-link text-light fw-semibold" href="<c:url value='/feed'/>">
                        <i class="bi bi-house-door-fill fs-5 d-none d-lg-block text-center"></i>
                        <span>Home</span>
                    </a>
                </li>
                <li class="nav-item me-2 position-relative">
                    <a class="nav-link text-light fw-semibold position-relative" href="<c:url value='/notifications'/>">
                        <i class="bi bi-bell-fill fs-5 d-none d-lg-block text-center"></i>
                        <span>Notifications</span>
                        <c:if test="${unreadNotificationCount > 0}">
                            <span class="badge rounded-pill bg-danger nav-icon-badge">${unreadNotificationCount}</span>
                        </c:if>
                    </a>
                </li>
                <li class="nav-item me-2 position-relative">
                    <a class="nav-link text-light fw-semibold position-relative" href="<c:url value='/messages'/>">
                        <i class="bi bi-chat-dots-fill fs-5 d-none d-lg-block text-center"></i>
                        <span>Messages</span>
                        <c:if test="${unreadMessageCount > 0}">
                            <span class="badge rounded-pill bg-danger nav-icon-badge">${unreadMessageCount}</span>
                        </c:if>
                    </a>
                </li>

                <c:if test="${pageContext.request.isUserInRole('ADMIN')}">
                    <li class="nav-item me-2">
                        <a class="nav-link text-danger fw-bold" href="<c:url value='/admin/dashboard'/>">
                            <i class="bi bi-shield-lock-fill fs-5 d-none d-lg-block text-center"></i>
                            <span>Admin</span>
                        </a>
                    </li>
                </c:if>

                <li class="nav-item dropdown ms-lg-2">
                    <a class="nav-link dropdown-toggle d-flex align-items-center" href="#" id="userDropdown" role="button" data-bs-toggle="dropdown">
                        <img src="<c:url value='${currentUser.profilePictureUrl}'/>" class="rounded-circle me-1" width="36" height="36" style="object-fit: cover;">
                        <span class="fw-semibold ms-1">${currentUser.firstName}</span>
                    </a>
                    <ul class="dropdown-menu dropdown-menu-end shadow border-0" aria-labelledby="userDropdown">
                        <li><a class="dropdown-item" href="<c:url value='/profile/${currentUser.username}'/>"><i class="bi bi-person me-2"></i>My Profile</a></li>
                        <li><a class="dropdown-item" href="<c:url value='/profile/edit'/>"><i class="bi bi-gear me-2"></i>Settings & Privacy</a></li>
                        <li><hr class="dropdown-divider"></li>
                        <li>
                            <form action="<c:url value='/logout'/>" method="POST" class="d-inline">
                                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                <button type="submit" class="dropdown-item text-danger"><i class="bi bi-box-arrow-right me-2"></i>Logout</button>
                            </form>
                        </li>
                    </ul>
                </li>
            </ul>
        </div>
    </div>
</nav>
