package com.example.spring_boot_demo1.service;

import com.example.spring_boot_demo1.pojo.AiCopyTask;

public interface AiCopyTaskService {
    Integer createTask(Integer goodsId);
    AiCopyTask getTask(Integer taskId);
}