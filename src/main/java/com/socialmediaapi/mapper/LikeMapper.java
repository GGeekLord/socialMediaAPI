package com.socialmediaapi.mapper;

import com.socialmediaapi.entity.Like;
import com.socialmediaapi.model.LikeDto;
import com.socialmediaapi.model.LikeRegistrationDto;

public class LikeMapper {

    public static Like likeRegistrationDtoToLike(LikeRegistrationDto likeRegistrationDto){
        return Like.builder()
                .user(likeRegistrationDto.getUser())
                .post(likeRegistrationDto.getPost())
                .build();
    }

    public static LikeDto likeToLikeDto(Like like){
        return LikeDto.builder()
                .id(like.getId())
                .postId(like.getPost().getId())
                .user(like.getUser())
                .build();
    }
}
