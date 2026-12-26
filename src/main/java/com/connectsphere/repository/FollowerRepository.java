package com.connectsphere.repository;

import com.connectsphere.entity.Follower;
import com.connectsphere.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FollowerRepository extends JpaRepository<Follower, Long> {

    Optional<Follower> findByFollowerAndFollowing(User follower, User following);

    boolean existsByFollowerAndFollowing(User follower, User following);

    void deleteByFollowerAndFollowing(User follower, User following);

    @Query("SELECT f.following FROM Follower f WHERE f.follower = :user")
    List<User> findFollowingUsersByUser(@Param("user") User user);

    @Query("SELECT f.follower FROM Follower f WHERE f.following = :user")
    List<User> findFollowerUsersByUser(@Param("user") User user);

    long countByFollower(User follower);

    long countByFollowing(User following);
}
