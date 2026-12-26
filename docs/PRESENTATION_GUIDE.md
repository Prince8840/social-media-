# ConnectSphere — Project Presentation & Defense Guide (Viva Ready)

This companion guide provides slide-by-slide presenter scripts, timing recommendations, and easy-to-explain viva Q&A answers for presenting **ConnectSphere**.

---

## Presentation Resources Overview

| Resource | Path | Description |
| :--- | :--- | :--- |
| **PowerPoint Deck** | [`ConnectSphere_Presentation.pptx`](file:///d:/social%20media%20app/ConnectSphere_Presentation.pptx) | Native widescreen (16:9) PowerPoint file formatted with dark cards, bullet lists, and 13 slides. |
| **Web Presentation** | [`docs/presentation.html`](file:///d:/social%20media%20app/docs/presentation.html) | Interactive HTML5 slide deck with keyboard controls (Arrow keys, Spacebar, `F` for Fullscreen). |
| **API Documentation** | [`docs/api-docs.md`](file:///d:/social%20media%20app/docs/api-docs.md) | Endpoint definitions for authentication, feed, posts, comments, messaging, and admin tools. |

---

## Slide Structure (13 Slides Agenda)

1. **Project Introduction / What is ConnectSphere?** (No technology names on slide 1)
2. **Problem Statement**
3. **Project Objectives**
4. **Main Features Overview**
5. **User Features**
6. **Admin Features & Governance**
7. **How the System Works (Basic Workflow)**
8. **Database Overview & Entities**
9. **Technologies Used**
10. **Security Features**
11. **Software Testing**
12. **Future Scope**
13. **Conclusion & Q&A**

---

## Slide-by-Slide Viva Presenter Scripts

### Slide 1: Project Introduction
> **Presenter:** "Good morning/afternoon respected examiners and professors. Today I am presenting **ConnectSphere**, a social networking platform that enables users to create profiles, connect with others, share posts, interact through likes and comments, and communicate through private messaging. The purpose of this project is to provide a secure and user-friendly platform where users can manage all their social activities in one place."

### Slide 2: Problem Statement
> **Presenter:** "In current web applications, users often face fragmented tools where sharing posts, networking, and direct messaging are separated across different platforms. Additionally, simple web applications lack proper security, password encryption, or administrative moderation tools. ConnectSphere solves these issues by providing a centralized, secure social hub."

### Slide 3: Project Objectives
> **Presenter:** "The main objectives of ConnectSphere are:
> 1. Secure identity management with encrypted passwords.
> 2. Profile customization including avatars, cover photos, and bio updates.
> 3. Content sharing with image uploads, likes, and comments.
> 4. Direct user-to-user private messaging.
> 5. Administrative governance tools to manage accounts and moderate content."

### Slide 4: Main Features Overview
> **Presenter:** "ConnectSphere provides four main feature pillars: Account & Security, User Profiles & Social Graph, Content & Interactivity, and Private Messaging with Admin Controls."

### Slide 5: User Features
> **Presenter:** "For standard users, ConnectSphere offers account registration, login, profile editing, post creation with images, dynamic like toggling, post commenting, follow/unfollow capability, direct private messaging, notifications, and search functionality."

### Slide 6: Admin Features
> **Presenter:** "Administrators have access to a moderation portal. Admins can view overall platform statistics, enable or disable user accounts, lock suspicious accounts, review and delete inappropriate posts or comments, and inspect security audit logs."

### Slide 7: How the System Works (Basic Workflow)
> **Presenter:** "The system workflow is simple: First, a user registers and logs in. Next, they publish a post with an optional photo. The system validates the input, saves the post into the MySQL database, and updates the timeline feed. Finally, followers can view the post, like it without refreshing the page, write comments, or send a direct message."

### Slide 8: Database Overview
> **Presenter:** "Our database schema consists of 8 main entities: `USERS`, `ROLES`, `POSTS`, `COMMENTS`, `LIKES`, `FOLLOWERS`, `MESSAGES`, and `NOTIFICATIONS`. Foreign keys link users to their posts, comments, likes, and messages."

### Slide 9: Technologies Used
> **Presenter:** "The project is implemented using actual industry-standard technologies:
> - **Backend Language & Framework**: Java 21 LTS with Spring Boot 3.3.2 and Apache Maven.
> - **Security & Persistence**: Spring Security 6 for authentication, Spring Data JPA and Hibernate 6 for database operations.
> - **Database**: MySQL 8.0 for primary database storage, with H2 in-memory database for testing.
> - **Frontend**: JSP and JSTL 3.0 templates with Bootstrap 5.3 and JavaScript for AJAX like updates."

### Slide 10: Security Features
> **Presenter:** "Security is implemented using five core mechanisms: BCrypt password hashing for encrypted credentials, Form-based authentication, Role-Based Access Control (`ROLE_USER` vs `ROLE_ADMIN`), CSRF token defense on form submissions, and global exception handling."

### Slide 11: Software Testing
> **Presenter:** "We tested the application using JUnit 5 for unit testing service logic, Mockito for mocking repository database calls, and Spring Security Test to verify route protection."

### Slide 12: Future Scope
> **Presenter:** "In the future, ConnectSphere can be enhanced by integrating WebSockets for real-time messaging, using cloud media storage for images, developing a mobile application version, and adding advanced engagement charts."

### Slide 13: Conclusion & Q&A
> **Presenter:** "In conclusion, ConnectSphere successfully fulfills all its objectives to provide a secure and interactive social platform using Java and Spring Boot. Thank you for your time, and I am happy to answer any questions."

---

## College Viva Q&A Cheat Sheet (Simple & Easy to Explain)

### Q1: What is the main purpose of your project?
**Answer:** ConnectSphere is a social networking web application where users can create profiles, share posts with images, like and comment on content, follow other users, send direct messages, and manage their social activity securely in one place.

### Q2: Which technologies did you use to build this project?
**Answer:** I built the backend using **Java 21** and **Spring Boot 3.3**, used **Spring Security 6** for authentication and password encryption, **Spring Data JPA** and **Hibernate** for database access, **MySQL 8** for data storage, and **JSP** with **Bootstrap 5** and **JavaScript** for the frontend UI.

### Q3: How do you secure user passwords in your database?
**Answer:** User passwords are never stored in plain text. When a user registers, **Spring Security** encrypts the password using the **BCrypt** hashing algorithm before saving it to the MySQL database. During login, BCrypt compares the entered password hash with the stored hash.

### Q4: What is the difference between ROLE_USER and ROLE_ADMIN in your project?
**Answer:** `ROLE_USER` allows standard users to manage their profiles, create posts, like/comment, follow users, and send direct messages. `ROLE_ADMIN` allows administrators to view platform statistics, enable or disable user accounts, lock accounts, delete posts, and check security logs.

### Q5: How does the post like feature work without refreshing the page?
**Answer:** The like button uses **JavaScript AJAX / Fetch API**. When the user clicks 'Like', a background HTTP request is sent to the Spring controller endpoint. The controller updates the database and returns a JSON response, allowing JavaScript to update the like counter on the screen without reloading the webpage.
