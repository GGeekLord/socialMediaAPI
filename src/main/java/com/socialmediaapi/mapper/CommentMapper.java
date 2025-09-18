package com.socialmediaapi.mapper;

import com.socialmediaapi.entity.Comment;
import com.socialmediaapi.model.CommentDto;
import com.socialmediaapi.model.CommentRegistrationDto;

public class CommentMapper {

    public static Comment commentRegistrationDtoToComment(CommentRegistrationDto commentRegistrationDto){
        return Comment.builder()
                .user(commentRegistrationDto.getUser())
                .post(commentRegistrationDto.getPost())
                .content(commentRegistrationDto.getContent())
                .build();
    }

    public static CommentDto commentToCommentDto(Comment comment){
        return CommentDto.builder()
                .id(comment.getId())
                .postId(comment.getPost().getId())
                .content(comment.getContent())
                .user(UserMapper.userToUserSummeryDto(comment.getUser()))
                .build();
    }
}
