<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Notifications – ConnectSphere"/>
<jsp:include page="../layout/header.jsp"/>
<jsp:include page="../layout/navbar.jsp"/>

<div class="container my-4 max-w-700">
    <div class="cs-card p-4">
        <div class="d-flex justify-content-between align-items-center mb-3 border-bottom pb-2">
            <h4 class="fw-bold mb-0"><i class="bi bi-bell-fill text-warning me-2"></i>Notifications</h4>
            <form action="<c:url value='/notifications/read-all'/>" method="POST">
                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                <button type="submit" class="btn btn-sm btn-outline-secondary rounded-pill">Mark All as Read</button>
            </form>
        </div>

        <c:choose>
            <c:when test="${empty notificationsPage.content}">
                <div class="text-center text-muted py-5">
                    <i class="bi bi-bell-slash display-4 text-secondary mb-3"></i>
                    <h5>No Notifications</h5>
                    <p class="small">When users like your posts, comment, follow you, or message you, notifications will appear here.</p>
                </div>
            </c:when>
            <c:otherwise>
                <div class="list-group list-group-flush">
                    <c:forEach var="notif" items="${notificationsPage.content}">
                        <div class="list-group-item d-flex justify-content-between align-items-center py-3 ${notif.read ? 'bg-transparent' : 'bg-transparent'}">
                            <div class="d-flex align-items-center">
                                <a href="<c:url value='/profile/${notif.actorUsername}'/>">
                                    <img src="<c:url value='${notif.actorProfilePictureUrl}'/>" class="rounded-circle me-3" width="44" height="44" style="object-fit: cover;">
                                </a>
                                <div>
                                    <span class="fw-bold text-light">${notif.actorFullName}</span>
                                    <c:choose>
                                        <c:when test="${notif.type == 'LIKE'}">
                                            liked your <a href="<c:url value='/posts/${notif.targetId}'/>" class="fw-semibold text-decoration-none">post</a>.
                                        </c:when>
                                        <c:when test="${notif.type == 'COMMENT'}">
                                            commented on your <a href="<c:url value='/posts/${notif.targetId}'/>" class="fw-semibold text-decoration-none">post</a>.
                                        </c:when>
                                        <c:when test="${notif.type == 'FOLLOW'}">
                                            started following your profile.
                                        </c:when>
                                        <c:when test="${notif.type == 'MESSAGE'}">
                                            sent you a <a href="<c:url value='/messages/${notif.actorUsername}'/>" class="fw-semibold text-decoration-none">direct message</a>.
                                        </c:when>
                                    </c:choose>
                                    <div class="text-muted extra-small">${notif.createdAt}</div>
                                </div>
                            </div>
                            <c:if test="${!notif.read}">
                                <form action="<c:url value='/notifications/${notif.id}/read'/>" method="POST">
                                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                    <button type="submit" class="btn btn-sm btn-link text-primary"><i class="bi bi-check-circle-fill fs-5"></i></button>
                                </form>
                            </c:if>
                        </div>
                    </c:forEach>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>
