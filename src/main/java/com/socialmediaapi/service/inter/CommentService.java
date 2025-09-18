package com.socialmediaapi.service.inter;

import com.socialmediaapi.entity.Comment;
import com.socialmediaapi.model.CommentDto;
import com.socialmediaapi.model.CommentRegistrationDto;
import org.springframework.data.domain.Page;

public interface CommentService {

    CommentDto saveComment(CommentRegistrationDto commentRegistrationDto);
    Boolean deleteCommentById(Long commentId);
    Boolean deleteCommentByPostId(Long commentId);
    Boolean deleteCommentByUserEmail(String userEmail);
    CommentDto updateComment(Long commentId, Comment comment);
    Page<CommentDto> getAllComment(Integer page , Integer size);
    CommentDto getCommentById(Long commentId);
    Page<CommentDto> getAllCommentByUserId(Long userId,Integer page , Integer size);
    Page<CommentDto> getAllCommentByUserEmail(String userEmail,Integer page , Integer size);
    Page<CommentDto> getAllCommentByPostId(Long postId,Integer page , Integer size);
}
