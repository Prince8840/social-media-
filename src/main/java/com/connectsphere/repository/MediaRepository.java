package com.connectsphere.repository;

import com.connectsphere.entity.Media;
import com.connectsphere.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MediaRepository extends JpaRepository<Media, Long> {
    List<Media> findByUploadedByOrderByCreatedAtDesc(User user);
}
