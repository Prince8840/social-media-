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
                <div class="p-3 border-bottom bg-light">
                    <h5 class="fw-bold mb-0"><i class="bi bi-chat-dots-fill text-primary me-2"></i>Messages</h5>
                </div>
                <div class="list-group list-group-flush max-height-600 overflow-auto">
                    <c:forEach var="p" items="${recentPartners}">
                        <a href="<c:url value='/messages/${p.username}'/>" class="list-group-item list-group-item-action p-3 ${p.username == partner.username ? 'active' : ''}">
                            <div class="d-flex align-items-center">
                                <img src="<c:url value='${p.profilePictureUrl}'/>" class="rounded-circle me-3" width="40" height="40" style="object-fit: cover;">
                                <div>
                                    <h6 class="mb-0 fw-bold">${p.fullName}</h6>
                                    <span class="small">@${p.username}</span>
                                </div>
                            </div>
                        </a>
                    </c:forEach>
                </div>
            </div>

            <!-- Active Conversation Area -->
            <div class="col-md-8 d-flex flex-column" style="height: 600px;">
                <!-- Header -->
                <div class="p-3 border-bottom bg-light d-flex align-items-center justify-content-between">
                    <div class="d-flex align-items-center">
                        <a href="<c:url value='/profile/${partner.username}'/>">
                            <img src="<c:url value='${partner.profilePictureUrl}'/>" class="rounded-circle me-2" width="40" height="40" style="object-fit: cover;">
                        </a>
                        <div>
                            <h6 class="fw-bold mb-0 text-dark">${partner.fullName}</h6>
                            <span class="text-muted small">@${partner.username}</span>
                        </div>
                    </div>
                </div>

                <!-- Message History Body -->
                <div class="p-3 flex-grow-1 overflow-auto bg-light" id="chatContainer">
                    <c:choose>
                        <c:when test="${empty messagesList}">
                            <div class="text-center text-muted my-5">
                                <p class="small">No message history yet. Send a message to start the conversation!</p>
                            </div>
                        </c:when>
                        <c:otherwise>
                            <c:forEach var="msg" items="${messagesList}">
                                <div class="d-flex mb-3 ${msg.senderUsername == currentUser.username ? 'justify-content-end' : 'justify-content-start'}">
                                    <c:if test="${msg.senderUsername != currentUser.username}">
                                        <img src="<c:url value='${msg.senderProfilePictureUrl}'/>" class="rounded-circle me-2 align-self-end" width="30" height="30" style="object-fit: cover;">
                                    </c:if>

                                    <div class="p-3 rounded-3 max-w-75 shadow-sm ${msg.senderUsername == currentUser.username ? 'bg-primary text-white' : 'bg-white text-dark'}">
                                        <p class="mb-1 text-wrap-break">${msg.content}</p>
                                        <div class="extra-small text-end ${msg.senderUsername == currentUser.username ? 'text-white-50' : 'text-muted'}">${msg.createdAt}</div>
                                    </div>
                                </div>
                            </c:forEach>
                        </c:otherwise>
                    </c:choose>
                </div>

                <!-- Send Form Footer -->
                <div class="p-3 border-top bg-white">
                    <form:form action="/messages/send" method="POST" modelAttribute="newMessageDto">
                        <form:hidden path="recipientId"/>
                        <div class="input-group">
                            <form:input path="content" class="form-control rounded-pill-start" placeholder="Write a message..." required="required"/>
                            <button type="submit" class="btn btn-primary rounded-pill-end px-4"><i class="bi bi-send-fill me-1"></i> Send</button>
                        </div>
                    </form:form>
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
</script>

<jsp:include page="../layout/footer.jsp"/>
