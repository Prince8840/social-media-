<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Messages – ConnectSphere"/>
<jsp:include page="../layout/header.jsp"/>
<jsp:include page="../layout/navbar.jsp"/>

<div class="container my-4">
    <div class="cs-card overflow-hidden shadow-sm">
        <div class="row g-0">
            <!-- Recent Contacts Pane -->
            <div class="col-md-4 border-end">
                <div class="p-3 border-bottom bg-transparent d-flex align-items-center justify-content-between">
                    <h5 class="fw-bold mb-0"><i class="bi bi-chat-dots-fill text-primary me-2"></i>Messages</h5>
                    <button type="button" class="btn btn-primary btn-sm rounded-pill px-3 shadow-sm" data-bs-toggle="modal" data-bs-target="#newChatModal">
                        <i class="bi bi-plus-lg me-1"></i>New Chat
                    </button>
                </div>
                <div class="list-group list-group-flush max-height-600 overflow-auto">
                    <c:choose>
                        <c:when test="${not empty recentPartners}">
                            <c:forEach var="partner" items="${recentPartners}">
                                <a href="<c:url value='/messages/${partner.username}'/>" class="list-group-item list-group-item-action p-3">
                                    <div class="d-flex align-items-center">
                                        <img src="<c:url value='${partner.profilePictureUrl}'/>" class="rounded-circle me-3 border" width="44" height="44" style="object-fit: cover;">
                                        <div>
                                            <h6 class="mb-0 fw-bold text-light">${partner.fullName}</h6>
                                            <span class="small text-muted">@${partner.username}</span>
                                        </div>
                                    </div>
                                </a>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <div class="p-3 bg-transparent border-bottom text-muted small fw-semibold text-uppercase">
                                <i class="bi bi-people-fill me-1 text-primary"></i> Suggested Contacts
                            </div>
                            <c:forEach var="user" items="${availableUsers}">
                                <a href="<c:url value='/messages/${user.username}'/>" class="list-group-item list-group-item-action p-3">
                                    <div class="d-flex align-items-center">
                                        <img src="<c:url value='${user.profilePictureUrl}'/>" class="rounded-circle me-3 border" width="44" height="44" style="object-fit: cover;">
                                        <div>
                                            <h6 class="mb-0 fw-bold text-light">${user.fullName}</h6>
                                            <span class="small text-muted">@${user.username}</span>
                                        </div>
                                    </div>
                                </a>
                            </c:forEach>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>

            <!-- Conversation Display Pane / User Selection -->
            <div class="col-md-8 p-4 bg-transparent d-flex flex-column justify-content-center align-items-center text-center" style="min-height: 440px; max-height: calc(100vh - 150px); overflow-y: auto;">
                <div class="max-w-600 w-100">
                    <i class="bi bi-chat-quote-fill display-4 text-primary mb-3"></i>
                    <h4 class="fw-bold">Start a Conversation</h4>
                    <p class="text-muted mb-4">Click on any contact below or on the left sidebar to open the chat window and send a message.</p>
                    
                    <div class="row row-cols-1 row-cols-sm-2 g-3 justify-content-center">
                        <c:forEach var="user" items="${availableUsers}">
                            <div class="col">
                                <a href="<c:url value='/messages/${user.username}'/>" class="text-decoration-none">
                                    <div class="card h-100 border rounded-3 p-3 shadow-sm text-center hover-shadow transition">
                                        <img src="<c:url value='${user.profilePictureUrl}'/>" class="rounded-circle mx-auto mb-2 border" width="64" height="64" style="object-fit: cover;">
                                        <h6 class="fw-bold mb-0 text-light">${user.fullName}</h6>
                                        <span class="small text-muted mb-3 d-block">@${user.username}</span>
                                        <span class="btn btn-primary btn-sm rounded-pill mt-auto w-100">
                                            <i class="bi bi-chat-fill me-1"></i> Start Chat
                                        </span>
                                    </div>
                                </a>
                            </div>
                        </c:forEach>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- New Chat Modal -->
<div class="modal fade" id="newChatModal" tabindex="-1" aria-labelledby="newChatModalLabel" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content border-0 shadow">
            <div class="modal-header bg-transparent">
                <h5 class="modal-title fw-bold" id="newChatModalLabel"><i class="bi bi-envelope-plus me-2 text-primary"></i>Start a New Chat</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body p-0">
                <div class="p-3 border-bottom">
                    <input type="text" id="userSearchInput" class="form-control rounded-pill" placeholder="Search people..." onkeyup="filterUsers()">
                </div>
                <div class="list-group list-group-flush max-height-400 overflow-auto" id="userListGroup">
                    <c:forEach var="u" items="${availableUsers}">
                        <div class="list-group-item d-flex align-items-center justify-content-between p-3 user-item-row" data-name="${u.fullName.toLowerCase()}" data-username="${u.username.toLowerCase()}">
                            <div class="d-flex align-items-center">
                                <img src="<c:url value='${u.profilePictureUrl}'/>" class="rounded-circle me-3 border" width="40" height="40" style="object-fit: cover;">
                                <div>
                                    <h6 class="mb-0 fw-bold text-light">${u.fullName}</h6>
                                    <span class="small text-muted">@${u.username}</span>
                                </div>
                            </div>
                            <a href="<c:url value='/messages/${u.username}'/>" class="btn btn-sm btn-primary rounded-pill px-3">
                                <i class="bi bi-chat-fill me-1"></i>Chat
                            </a>
                        </div>
                    </c:forEach>
                </div>
            </div>
        </div>
    </div>
</div>

<script>
    function filterUsers() {
        const query = document.getElementById('userSearchInput').value.toLowerCase();
        const rows = document.querySelectorAll('.user-item-row');
        rows.forEach(row => {
            const name = row.getAttribute('data-name');
            const username = row.getAttribute('data-username');
            if (name.includes(query) || username.includes(query)) {
                row.style.display = 'flex';
            } else {
                row.style.display = 'none';
            }
        });
    }
</script>

<jsp:include page="../layout/footer.jsp"/>

