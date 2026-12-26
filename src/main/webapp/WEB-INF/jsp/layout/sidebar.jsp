<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="cs-card p-3 mb-3 text-center">
    <div class="position-relative mb-3">
        <img src="<c:url value='${currentUser.coverPhotoUrl}'/>" class="w-100 rounded-top" style="height: 70px; object-fit: cover;">
        <img src="<c:url value='${currentUser.profilePictureUrl}'/>" class="rounded-circle border border-3 border-white position-absolute start-50 translate-middle-x" style="top: 30px; width: 68px; height: 68px; object-fit: cover;">
    </div>
    <div class="mt-4 pt-2">
        <h6 class="fw-bold mb-0">${currentUser.fullName}</h6>
        <p class="text-muted small mb-2">@${currentUser.username}</p>
        <p class="small text-secondary mb-3">${currentUser.bio != null ? currentUser.bio : 'No bio available'}</p>
    </div>

    <div class="row text-center border-top pt-2">
        <div class="col-4">
            <a href="<c:url value='/profile/${currentUser.username}'/>" class="text-decoration-none text-light">
                <div class="fw-bold">${currentUser.postsCount}</div>
                <div class="text-muted extra-small">Posts</div>
            </a>
        </div>
        <div class="col-4 border-start border-end">
            <a href="<c:url value='/profile/${currentUser.username}/followers'/>" class="text-decoration-none text-light">
                <div class="fw-bold">${currentUser.followersCount}</div>
                <div class="text-muted extra-small">Followers</div>
            </a>
        </div>
        <div class="col-4">
            <a href="<c:url value='/profile/${currentUser.username}/following'/>" class="text-decoration-none text-light">
                <div class="fw-bold">${currentUser.followingCount}</div>
                <div class="text-muted extra-small">Following</div>
            </a>
        </div>
    </div>
</div>

<div class="list-group cs-card overflow-hidden">
    <a href="<c:url value='/feed'/>" class="list-group-item list-group-item-action border-0 py-2.5">
        <i class="bi bi-newspaper me-2 text-primary"></i> News Feed
    </a>
    <a href="<c:url value='/messages'/>" class="list-group-item list-group-item-action border-0 py-2.5">
        <i class="bi bi-chat-left-text me-2 text-success"></i> Direct Messages
    </a>
    <a href="<c:url value='/notifications'/>" class="list-group-item list-group-item-action border-0 py-2.5">
        <i class="bi bi-bell me-2 text-warning"></i> Notifications
    </a>
    <a href="<c:url value='/profile/${currentUser.username}'/>" class="list-group-item list-group-item-action border-0 py-2.5">
        <i class="bi bi-person-circle me-2 text-info"></i> View Profile
    </a>
</div>
