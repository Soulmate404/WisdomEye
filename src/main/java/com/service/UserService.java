package com.service;

import com.mapper.UserMapper;
import com.module.LoginResult;
import com.module.User;
import com.util.JwtUtil;
import com.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;


    public List<User> getUserList() {
        return userMapper.getUserList();
    }

    public int createUser(String username, String password, boolean isAdmin) {
        // 检查用户名是否已存在
        if (userMapper.getUserByName(username) != null) {
            throw new RuntimeException("用户名已存在");
        }
        String encodedPassword = PasswordUtil.encode(password);
        return userMapper.insertUser(username, encodedPassword, isAdmin);
    }


    public int updatePassword(String username, String newPassword) {
        // 检查用户是否存在
        if (userMapper.getUserByName(username) == null) {
            throw new RuntimeException("用户不存在");
        }
        String encodedPassword = PasswordUtil.encode(newPassword);
        return userMapper.updatePasswordById(username, encodedPassword);
    }


    public int deleteUser(String username) {
        // 检查用户是否存在
        if (userMapper.getUserByName(username) == null) {
            throw new RuntimeException("用户不存在");
        }
        return userMapper.deleteUserById(username);
    }


    public int getUserId(String username) {
        User user = userMapper.getUserByName(username);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        return user.getId();
    }


    public LoginResult login(String username, String password) {
        User user = userMapper.getUserByName(username);
        if (user == null) {
            throw new RuntimeException("用户名不存在");
        }
        if (!PasswordUtil.match(password, user.getPassword())) {
            throw new RuntimeException("密码错误");
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("is_admin", user.getIs_admin());
        return LoginResult.builder()
                .id(user.getId())
                .username(username)
                .is_admin(user.getIs_admin())
                .token(JwtUtil.generateToken(claims))
                .build();
    }

} 