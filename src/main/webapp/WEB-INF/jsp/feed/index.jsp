<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<c:set var="pageTitle" value="Feed – ConnectSphere"/>
<jsp:include page="../layout/header.jsp"/>
<jsp:include page="../layout/navbar.jsp"/>

<div class="container my-4">
    <div class="row">
        <!-- Left Sidebar -->
        <div class="col-lg-3 d-none d-lg-block">
            <jsp:include page="../layout/sidebar.jsp"/>
        </div>

        <!-- Main Feed Content -->
        <div class="col-lg-6">
            <!-- Flash Messages -->
            <c:if test="${not empty successMessage}">
                <div class="alert alert-success alert-dismissible fade show" role="alert">
                    <i class="bi bi-check-circle-fill me-2"></i>${successMessage}
                    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                </div>
            </c:if>
            <c:if test="${not empty errorMessage}">
                <div class="alert alert-danger alert-dismissible fade show" role="alert">
                    <i class="bi bi-exclamation-triangle-fill me-2"></i>${errorMessage}
                    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                </div>
            </c:if>

            <!-- Post Creation Box -->
            <div class="cs-card p-3 mb-4">
                <div class="d-flex align-items-center mb-3">
                    <img src="<c:url value='${currentUser.profilePictureUrl}'/>" class="rounded-circle me-2" width="40" height="40" style="object-fit: cover;">
                    <span class="fw-semibold text-light">Share an update, ${currentUser.firstName}...</span>
                </div>

                <form:form action="/posts/create" method="POST" modelAttribute="postCreateDto" enctype="multipart/form-data">
                    <div class="mb-2">
                        <form:textarea path="content" class="form-control border-0 bg-transparent p-3" rows="3" placeholder="What's on your mind?" required="required"/>
                    </div>

                    <div class="text-center mb-2">
                        <img id="mediaFilePreview" class="img-fluid rounded d-none max-height-200" alt="Upload preview">
                    </div>

                    <div class="d-flex justify-content-between align-items-center border-top pt-2">
                        <div>
                            <label for="mediaFileInput" class="btn btn-sm btn-outline-secondary rounded-pill me-1 cursor-pointer">
                                <i class="bi bi-image text-success me-1"></i> Photo
                            </label>
                            <input type="file" id="mediaFileInput" name="mediaFile" accept="image/*" class="d-none">
                        </div>

                        <button type="submit" class="btn btn-primary btn-sm px-4 rounded-pill fw-semibold">Post</button>
                    </div>
                </form:form>
            </div>

            <!-- Feed Posts Stream -->
            <c:choose>
                <c:when test="${empty postsPage.content}">
                    <div class="cs-card p-5 text-center text-muted">
                        <i class="bi bi-postage-fill display-4 text-secondary mb-3"></i>
                        <h5>No Posts Yet</h5>
                        <p class="small">Follow other users or create your first post to see content in your feed!</p>
                    </div>
                </c:when>
                <c:otherwise>
                    <c:forEach var="post" items="${postsPage.content}">
                        <c:set var="post" value="${post}" scope="request"/>
                        <jsp:include page="post-card.jsp"/>
                    </c:forEach>

                    <!-- Pagination Navigation -->
                    <c:if test="${postsPage.totalPages > 1}">
                        <nav aria-label="Feed Pagination" class="my-4">
                            <ul class="pagination justify-content-center">
                                <li class="page-item ${postsPage.first ? 'disabled' : ''}">
                                    <a class="page-link" href="<c:url value='/feed?page=${postsPage.number - 1}'/>">Previous</a>
                                </li>
                                <c:forEach var="i" begin="0" end="${postsPage.totalPages - 1}">
                                    <li class="page-item ${postsPage.number == i ? 'active' : ''}">
                                        <a class="page-link" href="<c:url value='/feed?page=${i}'/>">${i + 1}</a>
                                    </li>
                                </c:forEach>
                                <li class="page-item ${postsPage.last ? 'disabled' : ''}">
                                    <a class="page-link" href="<c:url value='/feed?page=${postsPage.number + 1}'/>">Next</a>
                                </li>
                            </ul>
                        </nav>
                    </c:if>
                </c:otherwise>
            </c:choose>
        </div>

        <!-- Right Widgets -->
        <div class="col-lg-3 d-none d-lg-block">
            <div class="cs-card p-3 mb-3">
                <h6 class="fw-bold mb-3"><i class="bi bi-graph-up-arrow me-2 text-primary"></i>Platform Highlights</h6>
                <div class="small text-muted">
                    <p class="mb-2"><strong>Enterprise Features:</strong> Role-based Security, Session Audit, Responsive JSP UI, Spring Data JPA & Hibernate optimization.</p>
                    <hr>
                    <p class="mb-0">Need help? Visit the <a href="<c:url value='/search?type=users&q='/>" class="text-decoration-none fw-semibold">User Directory</a> to find colleagues.</p>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>
