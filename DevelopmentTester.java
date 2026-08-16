package com.laioffer.twitch;

import com.laioffer.twitch.user.UserService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DevelopmentTester implements ApplicationRunner {

    private final UserService userService;

    public DevelopmentTester(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void run(ApplicationArguments args) {
        // 使用 userService 的 register 方法，会自动对密码进行 BCrypt 加密并写入 authorities 权限表
        userService.register("user0", "password", "Foo", "Bar");
    }
}