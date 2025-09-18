package com.socialmediaapi.service.inter;

import com.socialmediaapi.entity.User;
import com.socialmediaapi.model.UserDto;
import com.socialmediaapi.model.UserRegistrationDto;
import org.springframework.data.domain.Page;

public interface UserService {

    UserDto saveUser(UserRegistrationDto userRegistrationDto);
    Boolean deleteUserById(Long userId);
    Boolean deleteUserByEmail(String email);
    UserDto updateUser(String email, User user);
    Page<UserDto> getAllUsers(Integer page, Integer size);
    UserDto getUserById(Long userId);
    UserDto getUserByEmail(String email);
    Page<UserDto> getAllUserFollowersById(Long userId, Integer page, Integer size);
    Page<UserDto> getAllUserFollowingById(Long userId,Integer page , Integer size);
    Page<UserDto> getAllUserFollowersByEmail(String email, Integer page , Integer size);
    Page<UserDto> getAllUserFollowingByEmail(String email,Integer page , Integer size);
}
