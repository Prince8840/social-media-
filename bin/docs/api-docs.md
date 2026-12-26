# ConnectSphere API Documentation

This document outlines the RESTful and MVC endpoints available within ConnectSphere Enterprise Platform.

---

## Authentication Endpoints

### `GET /login`
- **Description**: Render login page.
- **Access**: Public

### `POST /login`
- **Description**: Authenticate user credentials.
- **Parameters**: `usernameOrEmail`, `password`, `_csrf`
- **Response**: Redirect to `/feed` or `/admin/dashboard`

### `GET /register`
- **Description**: Render registration page.
- **Access**: Public

### `POST /register`
- **Description**: Register a new user account.
- **Body**: `RegisterRequestDto` (`username`, `email`, `password`, `confirmPassword`, `firstName`, `lastName`)
- **Response**: Redirect to `/login`

---

## Feed & Posts Endpoints

### `GET /feed`
- **Description**: Retrieve user's main news feed.
- **Query Params**: `page` (default: 0), `size` (default: 10)
- **Access**: Authenticated

### `POST /posts/create`
- **Description**: Create a new post with optional file attachment.
- **Body**: `content` (text), `mediaFile` (MultipartFile)
- **Access**: Authenticated

### `GET /posts/{id}`
- **Description**: View single post and its comment section.
- **Access**: Authenticated

### `POST /posts/{id}/delete`
- **Description**: Delete a post by ID.
- **Access**: Post Author or Admin

---

## Interactive Endpoints (AJAX)

### `POST /likes/toggle/{postId}`
- **Description**: Toggle like/unlike state for a post.
- **Headers**: `X-CSRF-TOKEN`
- **Response**: `{"liked": true/false, "postId": 123}`

### `POST /comments/api/add`
- **Description**: Submit a comment on a post via JSON AJAX.
- **Parameters**: `postId`, `content`
- **Response**: `CommentDto`

---

## Messaging & Notifications

### `GET /messages`
- **Description**: Direct message inbox and recent conversation list.

### `GET /messages/{username}`
- **Description**: Load conversation stream with a specific user.

### `POST /messages/send`
- **Description**: Send a direct message.

### `GET /notifications`
- **Description**: View user notifications.

---

## Administrative Endpoints

### `GET /admin/dashboard`
- **Description**: Analytical platform statistics overview.
- **Access**: `ROLE_ADMIN`

### `GET /admin/users`
- **Description**: User account management and moderation list.
- **Access**: `ROLE_ADMIN`

### `POST /admin/users/{id}/toggle-status`
- **Description**: Enable or disable user account.
- **Access**: `ROLE_ADMIN`

### `POST /admin/users/{id}/toggle-lock`
- **Description**: Lock or unlock user account.
- **Access**: `ROLE_ADMIN`
