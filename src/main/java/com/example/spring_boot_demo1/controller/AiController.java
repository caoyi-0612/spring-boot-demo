package com.example.spring_boot_demo1.controller;

import com.example.spring_boot_demo1.common.Result;
import com.example.spring_boot_demo1.service.AiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
public class AiController {

    @Autowired
    private AiService aiService;

    @GetMapping("/chat")
    public Result<String> chat(@RequestParam String message) {
        return Result.success(aiService.chat(message));
    }
}