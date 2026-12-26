# ConnectSphere Architectural UML & ER Diagrams

This document contains full UML specification diagrams in **Mermaid** format for ConnectSphere Enterprise Social Platform.

---

## 1. Entity Relationship (ER) Diagram

```mermaid
erDiagram
    USERS ||--o{ USER_ROLES : has
    ROLES ||--o{ USER_ROLES : assigned
    USERS ||--o{ POSTS : creates
    USERS ||--o{ COMMENTS : writes
    POSTS ||--o{ COMMENTS : contains
    USERS ||--o{ LIKES : gives
    POSTS ||--o{ LIKES : receives
    USERS ||--o{ FOLLOWERS : follows
    USERS ||--o{ FOLLOWERS : followed_by
    USERS ||--o{ MESSAGES : sends
    USERS ||--o{ MESSAGES : receives
    USERS ||--o{ NOTIFICATIONS : gets
    USERS ||--o{ MEDIA : uploads

    USERS {
        bigint id PK
        string username UK
        string email UK
        string password
        string first_name
        string last_name
        string bio
        string profile_picture_url
        string cover_photo_url
        boolean enabled
        boolean account_non_locked
        timestamp created_at
    }

    ROLES {
        bigint id PK
        string name UK
    }

    POSTS {
        bigint id PK
        bigint user_id FK
        text content
        string media_url
        int like_count
        int comment_count
        timestamp created_at
    }

    COMMENTS {
        bigint id PK
        bigint post_id FK
        bigint user_id FK
        string content
        timestamp created_at
    }

    LIKES {
        bigint id PK
        bigint post_id FK
        bigint user_id FK
        timestamp created_at
    }

    FOLLOWERS {
        bigint id PK
        bigint follower_id FK
        bigint following_id FK
        timestamp created_at
    }

    MESSAGES {
        bigint id PK
        bigint sender_id FK
        bigint recipient_id FK
        string content
        boolean is_read
        timestamp created_at
    }

    NOTIFICATIONS {
        bigint id PK
        bigint recipient_id FK
        bigint actor_id FK
        string type
        bigint target_id
        boolean is_read
        timestamp created_at
    }
```

---

## 2. Class Diagram

```mermaid
classDiagram
    class User {
        +Long id
        +String username
        +String email
        +String password
        +String firstName
        +String lastName
        +String bio
        +Set~Role~ roles
        +getFullName() String
    }

    class Post {
        +Long id
        +User author
        +String content
        +String mediaUrl
        +int likeCount
        +int commentCount
    }

    class UserService {
        <<interface>>
        +registerUser(RegisterRequestDto) User
        +getUserProfile(String, String) UserProfileDto
        +updateProfile(String, ProfileEditDto) UserProfileDto
    }

    class PostService {
        <<interface>>
        +createPost(PostCreateDto, String) PostResponseDto
        +getUserFeed(String, Pageable) Page~PostResponseDto~
    }

    class PostController {
        -PostService postService
        +createPost(PostCreateDto, UserDetails) String
        +viewPost(Long, UserDetails, Model) String
    }

    PostController --> PostService
    PostService --> PostRepository
    PostRepository --> Post
    Post --> User
```

---

## 3. Use Case Diagram

```mermaid
graph TD
    User((Standard User))
    Admin((Platform Admin))

    subgraph ConnectSphere Platform
        UC1[Register & Login]
        UC2[Update Profile & Photos]
        UC3[Create Post & Upload Media]
        UC4[Like & Comment on Posts]
        UC5[Follow/Unfollow Users]
        UC6[Send & Receive Direct Messages]
        UC7[View Notifications]
        UC8[View Admin Analytics Dashboard]
        UC9[Manage & Delete Users/Posts]
        UC10[Inspect Audit Security Logs]
    end

    User --> UC1
    User --> UC2
    User --> UC3
    User --> UC4
    User --> UC5
    User --> UC6
    User --> UC7

    Admin --> UC1
    Admin --> UC8
    Admin --> UC9
    Admin --> UC10
```

---

## 4. Sequence Diagram (Post Creation with Image Upload)

```mermaid
sequenceDiagram
    autonumber
    actor U as User (Browser)
    participant C as PostController
    participant S as PostService
    participant MS as MediaStorageService
    participant R as PostRepository
    participant DB as MySQL Database

    U->>C: POST /posts/create (content, imageFile)
    C->>S: createPost(createDto, username)
    alt Has Media File
        S->>MS: storeFile(mediaFile, author)
        MS-->>S: returns mediaUrl
    end
    S->>R: save(Post entity)
    R->>DB: INSERT INTO posts ...
    DB-->>R: Post saved with ID
    R-->>S: Saved Post Entity
    S-->>C: PostResponseDto
    C-->>U: Redirect to /feed (200 OK)
```

---

## 5. Activity Diagram (Authentication Flow)

```mermaid
stateDiagram-v2
    [*] --> SubmitCredentials
    SubmitCredentials --> ValidateInput
    ValidateInput --> CheckDatabase: Valid Input
    ValidateInput --> RejectForm: Invalid Format
    RejectForm --> [*]
    
    CheckDatabase --> CompareBCryptHash
    CompareBCryptHash --> Authenticated: Password Matches
    CompareBCryptHash --> AccessDenied: Password Mismatch
    
    AccessDenied --> [*]
    Authenticated --> EvaluateRole
    EvaluateRole --> AdminDashboard: Has ROLE_ADMIN
    EvaluateRole --> UserNewsFeed: Has ROLE_USER
```

---

## 6. Component Diagram

```mermaid
graph TB
    subgraph Presentation Layer
        JSP[JSP Views / Bootstrap 5 / JS]
    end

    subgraph Security Layer
        Sec[Spring Security 6 / BCrypt / Sessions]
    end

    subgraph Controller Layer
        AuthC[AuthController]
        FeedC[FeedController]
        ProfileC[ProfileController]
        AdminC[AdminController]
    end

    subgraph Service Layer
        UserS[UserService]
        PostS[PostService]
        MsgS[MessageService]
        AdminS[AdminService]
    end

    subgraph Data Access Layer
        UserR[UserRepository]
        PostR[PostRepository]
        MsgR[MessageRepository]
    end

    subgraph Database
        DB[(MySQL 8.0)]
    end

    JSP --> Sec
    Sec --> AuthC
    Sec --> FeedC
    Sec --> ProfileC
    Sec --> AdminC

    AuthC --> UserS
    FeedC --> PostS
    ProfileC --> UserS
    AdminC --> AdminS

    UserS --> UserR
    PostS --> PostR
    MsgS --> MsgR
    AdminS --> UserR

    UserR --> DB
    PostR --> DB
    MsgR --> DB
```

---

## 7. Deployment Diagram

```mermaid
graph LR
    subgraph Client Browser
        Client[Web Browser Desktop/Mobile]
    end

    subgraph Docker Infrastructure
        Nginx[Nginx Reverse Proxy :80]
        AppServer[Spring Boot Application Container :8080]
        DBServer[(MySQL 8 Database Container :3306)]
        Volume[(Persistent Uploads Volume /uploads)]
    end

    Client -->|HTTP/HTTPS| Nginx
    Nginx -->|Proxy Pass| AppServer
    AppServer -->|JDBC HikariCP| DBServer
    AppServer -->|File Storage| Volume
```
