package com.socialmediaapi.service.impl;

import com.socialmediaapi.entity.Authority;
import com.socialmediaapi.entity.User;
import com.socialmediaapi.exception.DuplicateException;
import com.socialmediaapi.exception.ResourceNotFoundException;
import com.socialmediaapi.mapper.UserMapper;
import com.socialmediaapi.model.UserDto;
import com.socialmediaapi.model.UserRegistrationDto;
import com.socialmediaapi.repository.AuthorityRepository;
import com.socialmediaapi.repository.UserRepository;
import com.socialmediaapi.service.inter.UserService;
import com.socialmediaapi.service.validation.Validation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

import static com.socialmediaapi.mapper.UserMapper.userRegistrationDtoToUser;
import static com.socialmediaapi.mapper.UserMapper.userToUserDto;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final Validation validation;
    private final AuthorityRepository authorityRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, Validation validation,
                           AuthorityRepository authorityRepository) {

        this.userRepository = userRepository;
        this.validation = validation;
        this.authorityRepository = authorityRepository;
    }

    @Override
    public UserDto saveUser(UserRegistrationDto userRegistrationDto) {

        if(userRepository.existsByEmail(userRegistrationDto.getEmail())) {
            throw new DuplicateException();
        }

        User savedUser = userRepository.save(userRegistrationDtoToUser(userRegistrationDto));

        Authority roleUser = authorityRepository.save(Authority.builder()
                        .name("ROLE_USER")
                        .user(savedUser)
                        .build());

        savedUser.setAuthorities(Set.of(roleUser));
        return userToUserDto(savedUser);

    }

    @Override
    public Boolean deleteUserById(Long userId) {

        if(!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("There is no user with ID : " + userId);
        }

        userRepository.deleteById(userId);
        return true;
    }

    @Override
    public Boolean deleteUserByEmail(String email) {

        if(!userRepository.existsByEmail(email)) {
            throw new ResourceNotFoundException("There is no user with email : " + email);
        }

        userRepository.deleteByEmail(email);
        return true;
    }


    @Override
    public UserDto updateUser(String email, User user) {

        AtomicReference<User> updateUser = new AtomicReference<>();

        userRepository.findByEmail(email).ifPresentOrElse(

                foundUser -> {
                    updateNonNullFields(foundUser, user);
                    updateUser.set(userRepository.save(foundUser));

                },

                () -> {throw new ResourceNotFoundException("There is no user with email : "
                        + email + "& ID : " + user.getId());}
        );

        return userToUserDto(updateUser.get());
    }

    @Override
    public Page<UserDto> getAllUsers(Integer page , Integer size) {
        return userRepository.findAll(validation.pageAndSizeValidation(page,size))
                .map(UserMapper::userToUserDto);
    }

    @Override
    public UserDto getUserById(Long userId) {
        return userToUserDto(userRepository.findById(userId).orElseThrow(() ->
                new ResourceNotFoundException("There is no user with ID : "+userId)));
    }

    @Override
    public UserDto getUserByEmail(String email) {
        return userToUserDto(userRepository.findByEmail(email).orElseThrow(()->
                new ResourceNotFoundException("There is no user with Email : " + email)));
    }

    @Override
    public Page<UserDto> getAllUserFollowersById(Long userId,Integer page , Integer size) {
        if (!userRepository.existsById(userId)){
            throw new ResourceNotFoundException("There is no user with ID : "+userId);
        }
        return userRepository.findAllFollowersById(userId,validation.pageAndSizeValidation(page,size))
                .map(UserMapper::userToUserDto);
    }

    @Override
    public Page<UserDto> getAllUserFollowingById(Long userId,Integer page , Integer size) {
        if (!userRepository.existsById(userId)){
            throw new ResourceNotFoundException("There is no user with ID : "+userId);
        }
        return userRepository.findAllFollowingById(userId,validation.pageAndSizeValidation(page,size))
                .map(UserMapper::userToUserDto);
    }

    @Override
    public Page<UserDto> getAllUserFollowersByEmail(String email,Integer page , Integer size) {
        if (!userRepository.existsByEmail(email)){
            throw new ResourceNotFoundException("There is no user with Email : " + email);
        }
        return userRepository.findAllFollowersByEmail(email,validation.pageAndSizeValidation(page,size))
                .map(UserMapper::userToUserDto);
    }

    @Override
    public Page<UserDto> getAllUserFollowingByEmail(String email,Integer page , Integer size) {
        if (!userRepository.existsByEmail(email)){
            throw new ResourceNotFoundException("There is no user with Email : " + email);
        }
        return userRepository.findAllFollowingByEmail(email,validation.pageAndSizeValidation(page,size))
                .map(UserMapper::userToUserDto);
    }

    private void updateNonNullFields(User updatedUser , User inputUser){
        if(inputUser.getId() != null)updatedUser.setId(inputUser.getId());
        if(inputUser.getEmail() != null)updatedUser.setEmail(inputUser.getEmail());
        if(inputUser.getUsername() != null)updatedUser.setUsername(inputUser.getUsername());
        if(inputUser.getBio() != null)updatedUser.setBio(inputUser.getBio());
        if(inputUser.getProfilePictureUrl() != null)updatedUser.setProfilePictureUrl(inputUser.getProfilePictureUrl());
        if(inputUser.getPosts() != null)updatedUser.setPosts(inputUser.getPosts());
        if(inputUser.getFollowers() != null)updatedUser.setFollowers(inputUser.getFollowers());
        if(inputUser.getFollowing() != null)updatedUser.setFollowing(inputUser.getFollowing());
        if(inputUser.getLikes() != null)updatedUser.setLikes(inputUser.getLikes());
        if(inputUser.getNotifications() != null)updatedUser.setNotifications(inputUser.getNotifications());
        if(inputUser.getComments() != null)updatedUser.setComments(inputUser.getComments());
    }




}
