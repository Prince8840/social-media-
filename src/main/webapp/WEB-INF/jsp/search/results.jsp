<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Search Results for '${query}' – ConnectSphere"/>
<jsp:include page="../layout/header.jsp"/>
<jsp:include page="../layout/navbar.jsp"/>

<div class="container my-4">
    <div class="row justify-content-center">
        <div class="col-lg-8">
            <div class="cs-card p-3 mb-4">
                <h5 class="fw-bold mb-3"><i class="bi bi-search me-2 text-primary"></i>Search ConnectSphere</h5>
                <form action="<c:url value='/search'/>" method="GET" class="row g-2">
                    <div class="col-md-8">
                        <input type="text" name="q" value="${query}" class="form-control" placeholder="Search users or posts..." required>
                    </div>
                    <div class="col-md-2">
                        <select name="type" class="form-select">
                            <option value="users" ${searchType == 'users' ? 'selected' : ''}>People</option>
                            <option value="posts" ${searchType == 'posts' ? 'selected' : ''}>Posts</option>
                        </select>
                    </div>
                    <div class="col-md-2">
                        <button type="submit" class="btn btn-primary w-100 fw-semibold">Search</button>
                    </div>
                </form>
            </div>

            <!-- Search Results Stream -->
            <c:choose>
                <c:when test="${searchType == 'posts'}">
                    <h6 class="fw-bold mb-3">Post Search Results</h6>
                    <c:choose>
                        <c:when test="${empty postsPage || empty postsPage.content}">
                            <div class="cs-card p-4 text-center text-muted">No posts found matching "${query}".</div>
                        </c:when>
                        <c:otherwise>
                            <c:forEach var="post" items="${postsPage.content}">
                                <c:set var="post" value="${post}" scope="request"/>
                                <jsp:include page="../feed/post-card.jsp"/>
                            </c:forEach>
                        </c:otherwise>
                    </c:choose>
                </c:when>
                <c:otherwise>
                    <h6 class="fw-bold mb-3">User Search Results</h6>
                    <c:choose>
                        <c:when test="${empty usersPage || empty usersPage.content}">
                            <div class="cs-card p-4 text-center text-muted">No users found matching "${query}".</div>
                        </c:when>
                        <c:otherwise>
                            <div class="cs-card p-3">
                                <div class="list-group list-group-flush">
                                    <c:forEach var="user" items="${usersPage.content}">
                                        <div class="list-group-item d-flex justify-content-between align-items-center py-3">
                                            <div class="d-flex align-items-center">
                                                <a href="<c:url value='/profile/${user.username}'/>">
                                                    <img src="<c:url value='${user.profilePictureUrl}'/>" class="rounded-circle me-3" width="48" height="48" style="object-fit: cover;">
                                                </a>
                                                <div>
                                                    <a href="<c:url value='/profile/${user.username}'/>" class="fw-bold text-light text-decoration-none d-block">${user.fullName}</a>
                                                    <span class="text-muted small">@${user.username}</span>
                                                    <p class="text-secondary small mb-0">${user.bio}</p>
                                                </div>
                                            </div>
                                            <a href="<c:url value='/profile/${user.username}'/>" class="btn btn-sm btn-outline-primary rounded-pill px-3">View Profile</a>
                                        </div>
                                    </c:forEach>
                                </div>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>
