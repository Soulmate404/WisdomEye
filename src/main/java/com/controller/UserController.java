package com.controller;

import com.alibaba.fastjson2.JSONObject;
import com.module.LoginResult;
import com.module.User;
import com.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/list")
    public JSONObject getUserList() {
        log.info("获取用户列表");
        JSONObject jsonObject = new JSONObject();
        try {
            List<User> userList = userService.getUserList();
            jsonObject.put("msg", "success");
            jsonObject.put("userList", userList);
        } catch (Exception e) {
            log.error("获取用户列表失败: {}", e.getMessage(), e);
            jsonObject.put("msg", "fail");
            jsonObject.put("error", "操作失败");
        }
        return jsonObject;
    }

    @PostMapping("/create")
    public JSONObject createUser(@RequestParam String username,
                               @RequestParam String password,
                               @RequestParam(defaultValue = "false") boolean isAdmin) {
        log.info("创建新用户: {}", username);
        JSONObject jsonObject = new JSONObject();
        try {
            int result = userService.createUser(username, password, isAdmin);
            jsonObject.put("msg", "success");
            jsonObject.put("result", result);
        } catch (RuntimeException e) {
            log.warn("创建用户失败: {}", e.getMessage(), e);
            jsonObject.put("msg", "fail");
            jsonObject.put("error", "操作失败");
        } catch (Exception e) {
            log.error("创建用户异常: {}", e.getMessage(), e);
            jsonObject.put("msg", "fail");
            jsonObject.put("error", "操作失败");
        }
        return jsonObject;
    }

    @PutMapping("/password")
    public JSONObject updatePassword(@RequestParam String username,
                                   @RequestParam String newPassword) {
        log.info("更新用户密码: {}", username);
        JSONObject jsonObject = new JSONObject();
        try {
            int result = userService.updatePassword(username, newPassword);
            jsonObject.put("msg", "success");
            jsonObject.put("result", result);
        } catch (RuntimeException e) {
            log.warn("更新密码失败: {}", e.getMessage(), e);
            jsonObject.put("msg", "fail");
            jsonObject.put("error", "操作失败");
        } catch (Exception e) {
            log.error("更新密码异常: {}", e.getMessage(), e);
            jsonObject.put("msg", "fail");
            jsonObject.put("error", "操作失败");
        }
        return jsonObject;
    }

    @DeleteMapping("/delete")
    public JSONObject deleteUser(@RequestParam String username) {
        log.info("删除用户: {}", username);
        JSONObject jsonObject = new JSONObject();
        try {
            int result = userService.deleteUser(username);
            jsonObject.put("msg", "success");
            jsonObject.put("result", result);
        } catch (RuntimeException e) {
            log.warn("删除用户失败: {}", e.getMessage(), e);
            jsonObject.put("msg", "fail");
            jsonObject.put("error", "操作失败");
        } catch (Exception e) {
            log.error("删除用户异常: {}", e.getMessage(), e);
            jsonObject.put("msg", "fail");
            jsonObject.put("error", "操作失败");
        }
        return jsonObject;
    }

    @GetMapping("/id")
    public JSONObject getUserId(@RequestParam String username) {
        log.info("获取用户ID: {}", username);
        JSONObject jsonObject = new JSONObject();
        try {
            int userId = userService.getUserId(username);
            jsonObject.put("msg", "success");
            jsonObject.put("userId", userId);
        } catch (RuntimeException e) {
            log.warn("获取用户ID失败: {}", e.getMessage(), e);
            jsonObject.put("msg", "fail");
            jsonObject.put("error", "操作失败");
        } catch (Exception e) {
            log.error("获取用户ID异常: {}", e.getMessage(), e);
            jsonObject.put("msg", "fail");
            jsonObject.put("error", "操作失败");
        }
        return jsonObject;
    }

    @PostMapping("/login")
    public JSONObject login(@RequestParam String username,
                          @RequestParam String password) {
        log.info("用户登录: {}", username);
        JSONObject jsonObject = new JSONObject();
        try {
            LoginResult result = userService.login(username, password);
            jsonObject.put("data", result);
            jsonObject.put("msg", "success");
            return jsonObject;

        } catch (RuntimeException e) {
            log.warn("用户登录失败: {}", e.getMessage(), e);
            jsonObject.put("msg", "fail");
            jsonObject.put("error", "用户名或密码错误");
        } catch (Exception e) {
            log.error("用户登录异常: {}", e.getMessage(), e);
            jsonObject.put("msg", "fail");
            jsonObject.put("error", "登录失败");
        }
        return jsonObject;
    }
    @GetMapping("/test")
    public JSONObject test() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("msg", "success");
        return jsonObject;
    }
}
