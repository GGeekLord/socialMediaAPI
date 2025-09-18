package com.socialmediaapi.model;

import com.socialmediaapi.entity.Post;
import com.socialmediaapi.entity.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.stereotype.Component;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Component
public class CommentRegistrationDto {

    @NotBlank(message = "Please enter content.")
    private String content;

    @NotNull
    private Post post;

    @NotNull
    private User user;

}
