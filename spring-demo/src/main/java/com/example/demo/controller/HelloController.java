package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 遉ｺ萓区而蛻ｶ蝎ｨ 窶・蛹・性 REST API 蜥・Thymeleaf 讓｡譚ｿ荳､遘肴ｨ｡蠑・ */
@Controller
public class HelloController {

    /**
     * REST API: GET /api/hello?name=xxx
     * 霑泌屓 JSON 蟄礼ｬｦ荳ｲ
     */
    @GetMapping("/api/hello")
    @ResponseBody
    public String hello(@RequestParam(defaultValue = "World") String name) {
        return "Hello, " + name + "!";
    }

    /**
     * 鬘ｵ髱｢: GET /hello?name=xxx
     * 霑泌屓 Thymeleaf 讓｡譚ｿ貂ｲ譟鍋噪 HTML
     */
    @GetMapping("/hello")
    public String helloPage(@RequestParam(defaultValue = "World") String name,
                            Model model) {
        model.addAttribute("name", name);
        return "hello";
    }
}
