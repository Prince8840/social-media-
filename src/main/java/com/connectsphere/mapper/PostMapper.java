package com.connectsphere.mapper;

import com.connectsphere.constants.AppConstants;
import com.connectsphere.dto.CommentDto;
import com.connectsphere.dto.PostResponseDto;
import com.connectsphere.entity.Post;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PostMapper {

    public PostResponseDto toDto(Post post, boolean likedByCurrentUser, List<CommentDto> comments) {
        if (post == null) {
            return null;
        }

        String authorAvatar = post.getAuthor().getProfilePictureUrl() != null && !post.getAuthor().getProfilePictureUrl().trim().isEmpty()
                ? post.getAuthor().getProfilePictureUrl() : AppConstants.DEFAULT_AVATAR;

        return PostResponseDto.builder()
                .id(post.getId())
                .content(post.getContent())
                .mediaUrl(post.getMediaUrl())
                .likeCount(post.getLikeCount())
                .commentCount(post.getCommentCount())
                .likedByCurrentUser(likedByCurrentUser)
                .authorId(post.getAuthor().getId())
                .authorUsername(post.getAuthor().getUsername())
                .authorFullName(post.getAuthor().getFullName())
                .authorProfilePictureUrl(authorAvatar)
                .createdAt(post.getCreatedAt())
                .updatedAt(post.getUpdatedAt())
                .comments(comments)
                .build();
    }
}
