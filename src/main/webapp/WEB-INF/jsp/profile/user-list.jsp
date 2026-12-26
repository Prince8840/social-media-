<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="${listTitle} – ConnectSphere"/>
<jsp:include page="../layout/header.jsp"/>
<jsp:include page="../layout/navbar.jsp"/>

<div class="container my-4 max-w-700">
    <div class="cs-card p-4">
        <h4 class="fw-bold mb-4">${listTitle}</h4>

        <c:choose>
            <c:when test="${empty usersList}">
                <p class="text-muted text-center py-4">No users found.</p>
            </c:when>
            <c:otherwise>
                <div class="list-group list-group-flush">
                    <c:forEach var="user" items="${usersList}">
                        <div class="list-group-item d-flex justify-content-between align-items-center py-3">
                            <div class="d-flex align-items-center">
                                <a href="<c:url value='/profile/${user.username}'/>">
                                    <img src="<c:url value='${user.profilePictureUrl}'/>" class="rounded-circle me-3" width="48" height="48" style="object-fit: cover;">
                                </a>
                                <div>
                                    <a href="<c:url value='/profile/${user.username}'/>" class="fw-bold text-light text-decoration-none h6 mb-0 d-block">${user.fullName}</a>
                                    <span class="text-muted small">@${user.username}</span>
                                    <p class="text-secondary small mb-0 text-truncate max-w-300">${user.bio}</p>
                                </div>
                            </div>
                            <div>
                                <c:if test="${!user.ownProfile}">
                                    <form action="<c:url value='/profile/${user.username}/follow'/>" method="POST" class="d-inline">
                                        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                        <button type="submit" class="btn btn-sm ${user.following ? 'btn-outline-secondary' : 'btn-primary'} rounded-pill px-3">
                                            ${user.following ? 'Following' : 'Follow'}
                                        </button>
                                    </form>
                                </c:if>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>
