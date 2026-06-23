package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 示例控制器 — 包含 REST API 和 Thymeleaf 模板两种模式
 */
@Controller
public class HelloController {

    /**
     * REST API: GET /api/hello?name=xxx
     * 返回 JSON 字符串
     */
    @GetMapping("/api/hello")
    @ResponseBody
    public String hello(@RequestParam(defaultValue = "World") String name) {
        return "Hello, " + name + "!";
    }

    /**
     * 页面: GET /hello?name=xxx
     * 返回 Thymeleaf 模板渲染的 HTML
     */
    @GetMapping("/hello")
    public String helloPage(@RequestParam(defaultValue = "World") String name,
                            Model model) {
        model.addAttribute("name", name);
        return "hello";
    }
}
