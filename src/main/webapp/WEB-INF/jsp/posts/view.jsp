<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Post by ${post.authorFullName} – ConnectSphere"/>
<jsp:include page="../layout/header.jsp"/>
<jsp:include page="../layout/navbar.jsp"/>

<div class="container my-4">
    <div class="row justify-content-center">
        <div class="col-lg-7">
            <jsp:include page="../feed/post-card.jsp"/>

            <!-- Comments Section -->
            <div class="cs-card p-3">
                <h6 class="fw-bold mb-3"><i class="bi bi-chat-left-text me-2"></i>Comments (${post.commentCount})</h6>

                <!-- Add Comment Form -->
                <form action="<c:url value='/comments/add'/>" method="POST" class="mb-4">
                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                    <input type="hidden" name="postId" value="${post.id}"/>
                    <div class="d-flex align-items-start">
                        <img src="<c:url value='${currentUser.profilePictureUrl}'/>" class="rounded-circle me-2" width="36" height="36" style="object-fit: cover;">
                        <div class="w-100">
                            <textarea name="content" class="form-control mb-2" rows="2" placeholder="Write a comment..." required></textarea>
                            <button type="submit" class="btn btn-primary btn-sm px-3 rounded-pill">Submit Comment</button>
                        </div>
                    </div>
                </form>

                <!-- Comments List -->
                <c:choose>
                    <c:when test="${empty post.comments}">
                        <p class="text-muted small text-center my-3">No comments yet. Be the first to comment!</p>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="comment" items="${post.comments}">
                            <div class="d-flex align-items-start border-top pt-3 mt-2">
                                <img src="<c:url value='${comment.authorProfilePictureUrl}'/>" class="rounded-circle me-2" width="36" height="36" style="object-fit: cover;">
                                <div class="w-100">
                                    <div class="d-flex justify-content-between align-items-center">
                                        <div>
                                            <a href="<c:url value='/profile/${comment.authorUsername}'/>" class="fw-bold text-light text-decoration-none">${comment.authorFullName}</a>
                                            <span class="text-muted small ms-2">@${comment.authorUsername}</span>
                                        </div>
                                        <c:if test="${comment.authorUsername == pageContext.request.userPrincipal.name || post.authorUsername == pageContext.request.userPrincipal.name}">
                                            <form action="<c:url value='/comments/${comment.id}/delete'/>" method="POST">
                                                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                                <input type="hidden" name="postId" value="${post.id}"/>
                                                <button type="submit" class="btn btn-sm text-danger p-0 border-0 bg-transparent"><i class="bi bi-trash"></i></button>
                                            </form>
                                        </c:if>
                                    </div>
                                    <p class="mb-1 text-secondary mt-1">${comment.content}</p>
                                </div>
                            </div>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>
