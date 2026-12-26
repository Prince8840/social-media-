package com.connectsphere.mapper;

import com.connectsphere.constants.AppConstants;
import com.connectsphere.dto.CommentDto;
import com.connectsphere.entity.Comment;
import org.springframework.stereotype.Component;

@Component
public class CommentMapper {

    public CommentDto toDto(Comment comment) {
        if (comment == null) {
            return null;
        }

        String authorAvatar = comment.getAuthor().getProfilePictureUrl() != null && !comment.getAuthor().getProfilePictureUrl().trim().isEmpty()
                ? comment.getAuthor().getProfilePictureUrl() : AppConstants.DEFAULT_AVATAR;

        return CommentDto.builder()
                .id(comment.getId())
                .postId(comment.getPost().getId())
                .content(comment.getContent())
                .authorId(comment.getAuthor().getId())
                .authorUsername(comment.getAuthor().getUsername())
                .authorFullName(comment.getAuthor().getFullName())
                .authorProfilePictureUrl(authorAvatar)
                .createdAt(comment.getCreatedAt())
                .build();
    }
}
