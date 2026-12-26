<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Messages – ConnectSphere"/>
<jsp:include page="../layout/header.jsp"/>
<jsp:include page="../layout/navbar.jsp"/>

<div class="container my-4">
    <div class="cs-card overflow-hidden">
        <div class="row g-0">
            <!-- Recent Contacts Pane -->
            <div class="col-md-4 border-end">
                <div class="p-3 border-bottom bg-light">
                    <h5 class="fw-bold mb-0"><i class="bi bi-chat-dots-fill text-primary me-2"></i>Messages</h5>
                </div>
                <div class="list-group list-group-flush max-height-600 overflow-auto">
                    <c:choose>
                        <c:when test="${empty recentPartners}">
                            <div class="p-4 text-center text-muted small">
                                No direct message conversations yet. Search for users or visit their profile to start chatting!
                            </div>
                        </c:when>
                        <c:otherwise>
                            <c:forEach var="partner" items="${recentPartners}">
                                <a href="<c:url value='/messages/${partner.username}'/>" class="list-group-item list-group-item-action p-3">
                                    <div class="d-flex align-items-center">
                                        <img src="<c:url value='${partner.profilePictureUrl}'/>" class="rounded-circle me-3" width="44" height="44" style="object-fit: cover;">
                                        <div>
                                            <h6 class="mb-0 fw-bold text-dark">${partner.fullName}</h6>
                                            <span class="small text-muted">@${partner.username}</span>
                                        </div>
                                    </div>
                                </a>
                            </c:forEach>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>

            <!-- Conversation Display Pane -->
            <div class="col-md-8 d-flex flex-column justify-content-center align-items-center p-5 text-center bg-white min-height-500">
                <i class="bi bi-chat-quote display-3 text-secondary mb-3"></i>
                <h4 class="fw-bold">Your Conversations</h4>
                <p class="text-muted max-w-400">Select a contact from the list on the left to view messages or send a new direct message.</p>
            </div>
        </div>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>
