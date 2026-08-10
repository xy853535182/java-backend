package com.pupumall.mall;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MallBackendApplication {

    public static void main(String[] args) {
        // 把当前类作为配置入口，创建 Spring 容器并启动内嵌 Web 服务器。
        SpringApplication.run(MallBackendApplication.class, args);
    }
}