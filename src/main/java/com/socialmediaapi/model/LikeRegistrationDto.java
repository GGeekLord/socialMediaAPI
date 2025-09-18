package com.socialmediaapi.model;

import com.socialmediaapi.entity.Post;
import com.socialmediaapi.entity.User;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.stereotype.Component;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Component
public class LikeRegistrationDto {

    @NotNull
    private User user;

    @NotNull
    private Post post;
}
