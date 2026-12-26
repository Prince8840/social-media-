package com.connectsphere.repository;

import com.connectsphere.entity.Message;
import com.connectsphere.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {

    @Query("SELECT m FROM Message m WHERE (m.sender = :user1 AND m.recipient = :user2) OR (m.sender = :user2 AND m.recipient = :user1) ORDER BY m.createdAt ASC")
    List<Message> findConversation(@Param("user1") User user1, @Param("user2") User user2);

    @Query("SELECT m FROM Message m WHERE (m.sender = :user1 AND m.recipient = :user2) OR (m.sender = :user2 AND m.recipient = :user1) ORDER BY m.createdAt DESC")
    Page<Message> findConversationPaged(@Param("user1") User user1, @Param("user2") User user2, Pageable pageable);

    long countByRecipientAndIsReadFalse(User recipient);

    @Query("SELECT DISTINCT u FROM User u WHERE u.id IN (SELECT m.recipient.id FROM Message m WHERE m.sender = :user) OR u.id IN (SELECT m.sender.id FROM Message m WHERE m.recipient = :user)")
    List<User> findRecentConversationPartners(@Param("user") User user);
}
