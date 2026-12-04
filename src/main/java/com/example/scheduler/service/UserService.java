package com.example.scheduler.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.scheduler.dto.LoginRequestDto;
import com.example.scheduler.dto.LoginResponseDto;
import com.example.scheduler.dto.UserCreateRequestDto;
import com.example.scheduler.dto.UserResponseDto;
import com.example.scheduler.dto.UserUpdateRequestDto;
import com.example.scheduler.entity.User;
import com.example.scheduler.repository.UserRepository;
import com.example.scheduler.exception.*;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class UserService {
    private final UserRepository userRepository;

    @Transactional
    public UserResponseDto createUser(UserCreateRequestDto requestDto) {
        User user = userRepository.save(requestDto.toEntity());
        return new UserResponseDto(user);
    }

    @Transactional(readOnly = true)
    public LoginResponseDto login(LoginRequestDto requestDto) {
        User user = userRepository.findByEmail(requestDto.email())
            .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 이메일입니다."));
        if (!user.getPassword().equals(requestDto.password())) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }
        return new LoginResponseDto(user);
    }

    @Transactional(readOnly = true)
    public List<UserResponseDto> getUsers() { 
        return userRepository.findAll().stream()
            .map(UserResponseDto::new)
            .toList();
    }

    @Transactional(readOnly = true)
    public UserResponseDto getUser(Integer id) {
        User user = findUserById(id);
        return new UserResponseDto(user);
    }

    @Transactional
    public UserResponseDto updateUser(Integer id, UserUpdateRequestDto requestDto){
        if (requestDto.name() == null && requestDto.email() == null) {
            throw new IllegalArgumentException("수정할 유저명 또는 이메일을 하나 이상 입력해주세요.");
        }

        User user = findUserById(id);
        user.update(requestDto.name(), requestDto.email());
        userRepository.flush();
        return new UserResponseDto(user);
    }

    @Transactional
    public void deleteUser(Integer id) {
        User user = findUserById(id);
        userRepository.delete(user);
        return;
    }

    private User findUserById(Integer id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("해당 유저가 존재하지 않습니다. ID: " + id));
    }
}
