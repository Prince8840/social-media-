<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="${profile.fullName} (@${profile.username}) – ConnectSphere"/>
<jsp:include page="../layout/header.jsp"/>
<jsp:include page="../layout/navbar.jsp"/>

<div class="container my-4">
    <!-- Profile Banner & Header -->
    <div class="cs-card mb-4 overflow-hidden">
        <div class="profile-cover-container">
            <img src="<c:url value='${profile.coverPhotoUrl}'/>" class="profile-cover-img" alt="Cover Photo">
            <img src="<c:url value='${profile.profilePictureUrl}'/>" class="profile-avatar-overlay" alt="Profile Picture">
        </div>

        <div class="profile-info-header">
            <div class="d-flex justify-content-between align-items-start flex-wrap">
                <div>
                    <h3 class="fw-bold mb-0">${profile.fullName}</h3>
                    <p class="text-muted mb-2">@${profile.username}</p>
                    <p class="text-secondary max-w-600 mb-3">${profile.bio != null ? profile.bio : 'No bio added yet.'}</p>
                </div>

                <div>
                    <c:choose>
                        <c:when test="${profile.ownProfile}">
                            <a href="<c:url value='/profile/edit'/>" class="btn btn-outline-primary fw-semibold rounded-pill px-4">
                                <i class="bi bi-pencil-square me-1"></i> Edit Profile
                            </a>
                        </c:when>
                        <c:otherwise>
                            <form action="<c:url value='/profile/${profile.username}/follow'/>" method="POST" class="d-inline">
                                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                <button type="submit" class="btn ${profile.following ? 'btn-outline-secondary' : 'btn-primary'} fw-semibold rounded-pill px-4 me-2">
                                    <i class="bi ${profile.following ? 'bi-person-check' : 'bi-person-plus'} me-1"></i>
                                    ${profile.following ? 'Following' : 'Follow'}
                                </button>
                            </form>
                            <a href="<c:url value='/messages/${profile.username}'/>" class="btn btn-outline-primary fw-semibold rounded-pill px-3">
                                <i class="bi bi-envelope me-1"></i> Message
                            </a>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>

            <div class="d-flex gap-4 border-top pt-3 mt-2 text-center">
                <div>
                    <span class="fw-bold h5 mb-0">${profile.postsCount}</span>
                    <div class="text-muted small">Posts</div>
                </div>
                <div>
                    <a href="<c:url value='/profile/${profile.username}/followers'/>" class="text-decoration-none text-light">
                        <span class="fw-bold h5 mb-0">${profile.followersCount}</span>
                        <div class="text-muted small">Followers</div>
                    </a>
                </div>
                <div>
                    <a href="<c:url value='/profile/${profile.username}/following'/>" class="text-decoration-none text-light">
                        <span class="fw-bold h5 mb-0">${profile.followingCount}</span>
                        <div class="text-muted small">Following</div>
                    </a>
                </div>
            </div>
        </div>
    </div>

    <!-- User Posts Grid/Stream -->
    <div class="row justify-content-center">
        <div class="col-lg-8">
            <h5 class="fw-bold mb-3"><i class="bi bi-grid-3x3-gap me-2"></i>Posts by ${profile.firstName}</h5>

            <c:choose>
                <c:when test="${empty userPosts.content}">
                    <div class="cs-card p-5 text-center text-muted">
                        <i class="bi bi-journal-x display-4 mb-3 text-secondary"></i>
                        <h5>No Posts Created</h5>
                        <p class="small">${profile.firstName} has not published any posts yet.</p>
                    </div>
                </c:when>
                <c:otherwise>
                    <c:forEach var="post" items="${userPosts.content}">
                        <c:set var="post" value="${post}" scope="request"/>
                        <jsp:include page="../feed/post-card.jsp"/>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>
