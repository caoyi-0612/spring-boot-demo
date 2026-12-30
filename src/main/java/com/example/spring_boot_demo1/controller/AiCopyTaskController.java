package com.example.spring_boot_demo1.controller;

import com.example.spring_boot_demo1.common.Result;
import com.example.spring_boot_demo1.pojo.AiCopyTask;
import com.example.spring_boot_demo1.service.AiCopyTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai/copy-task")
public class AiCopyTaskController {

    @Autowired
    private AiCopyTaskService taskService;

    @PostMapping
    public Result<Integer> create(@RequestParam Integer goodsId) {
        return Result.success(taskService.createTask(goodsId));
    }

    @GetMapping("/{id}")
    public Result<AiCopyTask> get(@PathVariable Integer id) {
        return Result.success(taskService.getTask(id));
    }
}