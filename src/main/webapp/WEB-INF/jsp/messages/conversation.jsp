<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<c:set var="pageTitle" value="Chat with ${partner.fullName} – ConnectSphere"/>
<jsp:include page="../layout/header.jsp"/>
<jsp:include page="../layout/navbar.jsp"/>

<div class="container my-4">
    <div class="cs-card overflow-hidden">
        <div class="row g-0">
            <!-- Recent Contacts Pane -->
            <div class="col-md-4 border-end d-none d-md-block">
                <div class="p-3 border-bottom bg-transparent d-flex align-items-center justify-content-between">
                    <h5 class="fw-bold mb-0"><i class="bi bi-chat-dots-fill text-primary me-2"></i>Messages</h5>
                    <button type="button" class="btn btn-primary btn-sm rounded-pill px-3 shadow-sm" data-bs-toggle="modal" data-bs-target="#newChatModal">
                        <i class="bi bi-plus-lg me-1"></i>New Chat
                    </button>
                </div>
                <div class="list-group list-group-flush max-height-600 overflow-auto">
                    <c:choose>
                        <c:when test="${not empty recentPartners}">
                            <c:forEach var="p" items="${recentPartners}">
                                <a href="<c:url value='/messages/${p.username}'/>" class="list-group-item list-group-item-action p-3 ${p.username == partner.username ? 'active' : ''}">
                                    <div class="d-flex align-items-center">
                                        <img src="<c:url value='${p.profilePictureUrl}'/>" class="rounded-circle me-3 border" width="40" height="40" style="object-fit: cover;">
                                        <div>
                                            <h6 class="mb-0 fw-bold">${p.fullName}</h6>
                                            <span class="small">@${p.username}</span>
                                        </div>
                                    </div>
                                </a>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <c:forEach var="p" items="${availableUsers}">
                                <a href="<c:url value='/messages/${p.username}'/>" class="list-group-item list-group-item-action p-3 ${p.username == partner.username ? 'active' : ''}">
                                    <div class="d-flex align-items-center">
                                        <img src="<c:url value='${p.profilePictureUrl}'/>" class="rounded-circle me-3 border" width="40" height="40" style="object-fit: cover;">
                                        <div>
                                            <h6 class="mb-0 fw-bold">${p.fullName}</h6>
                                            <span class="small">@${p.username}</span>
                                        </div>
                                    </div>
                                </a>
                            </c:forEach>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>

            <!-- Active Conversation Area -->
            <div class="col-md-8 d-flex flex-column" style="height: 480px; max-height: calc(100vh - 150px);">
                <!-- Header -->
                <div class="p-3 border-bottom bg-transparent d-flex align-items-center justify-content-between flex-shrink-0">
                    <div class="d-flex align-items-center">
                        <a href="<c:url value='/profile/${partner.username}'/>">
                            <img src="<c:url value='${partner.profilePictureUrl}'/>" class="rounded-circle me-2 border" width="40" height="40" style="object-fit: cover;">
                        </a>
                        <div>
                            <h6 class="fw-bold mb-0 text-light">${partner.fullName}</h6>
                            <span class="text-muted small">@${partner.username}</span>
                        </div>
                    </div>
                </div>

                <!-- Message History Body -->
                <div class="p-3 flex-grow-1 overflow-auto bg-transparent" id="chatContainer">
                    <c:choose>
                        <c:when test="${empty messagesList}">
                            <div class="text-center text-muted my-4">
                                <i class="bi bi-chat-dots display-6 text-secondary mb-2 d-block"></i>
                                <p class="small fw-semibold mb-1">No message history yet.</p>
                                <p class="extra-small text-secondary">Type a message in the box below to start the conversation!</p>
                            </div>
                        </c:when>
                        <c:otherwise>
                            <c:forEach var="msg" items="${messagesList}">
                                <div class="d-flex mb-3 ${msg.senderUsername == currentUser.username ? 'justify-content-end' : 'justify-content-start'}">
                                    <c:if test="${msg.senderUsername != currentUser.username}">
                                        <img src="<c:url value='${msg.senderProfilePictureUrl}'/>" class="rounded-circle me-2 align-self-end border" width="30" height="30" style="object-fit: cover;">
                                    </c:if>

                                    <div class="p-3 rounded-3 max-w-75 shadow-sm ${msg.senderUsername == currentUser.username ? 'bg-primary text-white' : 'bg-transparent text-light'}">
                                        <p class="mb-1 text-wrap-break">${msg.content}</p>
                                        <div class="extra-small text-end ${msg.senderUsername == currentUser.username ? 'text-white-50' : 'text-muted'}">${msg.createdAt}</div>
                                    </div>
                                </div>
                            </c:forEach>
                        </c:otherwise>
                    </c:choose>
                </div>

                <!-- Send Form Footer (Always visible at bottom) -->
                <div class="p-3 border-top bg-transparent flex-shrink-0">
                    <form action="<c:url value='/messages/send'/>" method="POST">
                        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                        <input type="hidden" name="recipientId" value="${partner.id}"/>
                        <div class="input-group">
                            <input type="text" name="content" class="form-control rounded-pill-start" placeholder="Type your message here..." required="required" autocomplete="off" autofocus="autofocus"/>
                            <button type="submit" class="btn btn-primary rounded-pill-end px-4 fw-bold">
                                <i class="bi bi-send-fill me-1"></i> Send
                            </button>
                        </div>
                    </form>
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
    // Auto scroll chat to bottom
    document.addEventListener("DOMContentLoaded", function() {
        const chatContainer = document.getElementById("chatContainer");
        if (chatContainer) {
            chatContainer.scrollTop = chatContainer.scrollHeight;
        }
    });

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
