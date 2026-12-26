/**
 * ConnectSphere Platform Client-side JavaScript Handler
 */
document.addEventListener("DOMContentLoaded", function () {
    // CSRF Protection Helper for AJAX Requests
    const csrfToken = document.querySelector("meta[name='_csrf']")?.getAttribute("content");
    const csrfHeader = document.querySelector("meta[name='_csrf_header']")?.getAttribute("content");

    // Initialize Tooltips & Popovers if Bootstrap is present
    if (typeof bootstrap !== 'undefined') {
        const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
        tooltipTriggerList.map(function (tooltipTriggerEl) {
            return new bootstrap.Tooltip(tooltipTriggerEl);
        });
    }

    // Like Toggle AJAX handler
    document.querySelectorAll(".btn-like-toggle").forEach(button => {
        button.addEventListener("click", function (e) {
            e.preventDefault();
            const postId = this.getAttribute("data-post-id");
            if (!postId) return;

            const headers = {
                'Content-Type': 'application/json'
            };
            if (csrfHeader && csrfToken) {
                headers[csrfHeader] = csrfToken;
            }

            fetch(`/likes/toggle/${postId}`, {
                method: 'POST',
                headers: headers
            })
            .then(response => response.json())
            .then(data => {
                const countSpan = document.getElementById(`like-count-${postId}`);
                const icon = this.querySelector("i");

                if (countSpan) {
                    let currentCount = parseInt(countSpan.textContent) || 0;
                    if (data.liked) {
                        countSpan.textContent = currentCount + 1;
                        this.classList.add("liked", "text-primary");
                        if (icon) icon.className = "bi bi-hand-thumbs-up-fill me-1";
                    } else {
                        countSpan.textContent = Math.max(0, currentCount - 1);
                        this.classList.remove("liked", "text-primary");
                        if (icon) icon.className = "bi bi-hand-thumbs-up me-1";
                    }
                }
            })
            .catch(error => console.error("Error toggling like:", error));
        });
    });

    // Image Upload Preview handler
    const mediaInput = document.getElementById("mediaFileInput");
    const mediaPreview = document.getElementById("mediaFilePreview");

    if (mediaInput && mediaPreview) {
        mediaInput.addEventListener("change", function () {
            const file = this.files[0];
            if (file) {
                const reader = new FileReader();
                reader.onload = function (e) {
                    mediaPreview.src = e.target.result;
                    mediaPreview.classList.remove("d-none");
                };
                reader.readAsDataURL(file);
            } else {
                mediaPreview.classList.add("d-none");
            }
        });
    }
});
