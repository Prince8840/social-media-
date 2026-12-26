<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="cs-card p-3 mb-3">
    <!-- Post Author Header -->
    <div class="d-flex align-items-center justify-content-between mb-2">
        <div class="d-flex align-items-center">
            <a href="<c:url value='/profile/${post.authorUsername}'/>">
                <img src="<c:url value='${post.authorProfilePictureUrl}'/>" class="post-author-avatar me-2">
            </a>
            <div>
                <a href="<c:url value='/profile/${post.authorUsername}'/>" class="fw-bold text-dark text-decoration-none">
                    ${post.authorFullName}
                </a>
                <div class="text-muted small">@${post.authorUsername} &bull; ${post.createdAt}</div>
            </div>
        </div>

        <c:if test="${not empty pageContext.request.userPrincipal}">
            <c:if test="${post.authorUsername == pageContext.request.userPrincipal.name || pageContext.request.isUserInRole('ADMIN')}">
                <div class="dropdown">
                    <button class="btn btn-sm btn-link text-muted" type="button" data-bs-toggle="dropdown">
                        <i class="bi bi-three-dots"></i>
                    </button>
                    <ul class="dropdown-menu dropdown-menu-end shadow-sm">
                        <li>
                            <form action="<c:url value='/posts/${post.id}/delete'/>" method="POST" onsubmit="return confirm('Are you sure you want to delete this post?');">
                                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                <button type="submit" class="dropdown-item text-danger"><i class="bi bi-trash me-2"></i>Delete Post</button>
                            </form>
                        </li>
                    </ul>
                </div>
            </c:if>
        </c:if>
    </div>

    <!-- Post Content Body -->
    <div class="post-content mb-3">
        <p class="mb-2 text-wrap-break">${post.content}</p>
        <c:if test="${not empty post.mediaUrl}">
            <img src="<c:url value='${post.mediaUrl}'/>" class="post-media-img shadow-sm" alt="Post Image">
        </c:if>
    </div>

    <!-- Post Metrics & Actions -->
    <div class="d-flex justify-content-between text-muted small px-1 mb-2">
        <span><i class="bi bi-hand-thumbs-up-fill text-primary me-1"></i><span id="like-count-${post.id}">${post.likeCount}</span> Likes</span>
        <span><a href="<c:url value='/posts/${post.id}'/>" class="text-muted text-decoration-none">${post.commentCount} Comments</a></span>
    </div>

    <div class="post-actions-bar">
        <button type="button" class="btn-post-action btn-like-toggle ${post.likedByCurrentUser ? 'liked text-primary' : ''}" data-post-id="${post.id}">
            <i class="bi ${post.likedByCurrentUser ? 'bi-hand-thumbs-up-fill' : 'bi-hand-thumbs-up'} me-1"></i> Like
        </button>
        <a href="<c:url value='/posts/${post.id}'/>" class="btn-post-action text-decoration-none">
            <i class="bi bi-chat-square me-1"></i> Comment
        </a>
    </div>

    <!-- Quick Comments Preview -->
    <c:if test="${not empty post.comments}">
        <div class="bg-light p-2 rounded mt-3">
            <c:forEach var="comment" items="${post.comments}" varStatus="status">
                <c:if test="${status.index < 3}">
                    <div class="d-flex align-items-start mb-2">
                        <img src="<c:url value='${comment.authorProfilePictureUrl}'/>" class="rounded-circle me-2" width="28" height="28" style="object-fit: cover;">
                        <div class="bg-white p-2 rounded shadow-sm w-100">
                            <a href="<c:url value='/profile/${comment.authorUsername}'/>" class="fw-bold text-dark small text-decoration-none">${comment.authorFullName}</a>
                            <span class="small text-secondary ms-1">${comment.content}</span>
                        </div>
                    </div>
                </c:if>
            </c:forEach>
        </div>
    </c:if>
</div>
