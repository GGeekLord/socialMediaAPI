package com.socialmediaapi.mapper;

import com.socialmediaapi.entity.Comment;
import com.socialmediaapi.entity.Like;
import com.socialmediaapi.entity.Post;
import com.socialmediaapi.model.PostDto;
import com.socialmediaapi.model.PostRegistrationDto;

import java.util.Set;
import java.util.stream.Collectors;

public class PostMapper {

    private PostMapper () {}

    public static Post postRegistrationDtoToPost(PostRegistrationDto postRegistrationDto){
        return Post.builder()
                .content(postRegistrationDto.getContent())
                .user(postRegistrationDto.getUser())
                .imageUrl(postRegistrationDto.getImageUrl())
                .build();
    }

    public static PostDto postToPostDto(Post post){
        Set<Long> likes;
        Set<Long> commentId;

        if (null != post.getComments()){
            commentId=post.getComments().stream()
                    .map(Comment::getId)
                    .collect(Collectors.toSet());
        }else {
            commentId = Set.of();
        }

        if (null != post.getLikes()){
            likes= post.getLikes().stream()
                    .map(Like::getId)
                    .collect(Collectors.toSet());
        }else {
            likes = Set.of();
        }

        return PostDto.builder()
                .id(post.getId())
                .likeId(likes)
                .commentId(commentId)
                .content(post.getContent())
                .imageUrl(post.getImageUrl())
                .user(UserMapper.userToUserSummeryDto(post.getUser()))
                .build();
    }
}
