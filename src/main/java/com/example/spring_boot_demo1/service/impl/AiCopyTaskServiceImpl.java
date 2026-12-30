package com.example.spring_boot_demo1.service.impl;

import com.example.spring_boot_demo1.common.ResultCode;
import com.example.spring_boot_demo1.exception.BizException;
import com.example.spring_boot_demo1.mapper.AiCopyTaskMapper;
import com.example.spring_boot_demo1.pojo.AiCopyTask;
import com.example.spring_boot_demo1.service.AiCopyTaskService;
import com.example.spring_boot_demo1.service.GoodsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AiCopyTaskServiceImpl implements AiCopyTaskService {

    private static final Logger log = LoggerFactory.getLogger(AiCopyTaskServiceImpl.class);

    @Autowired
    private AiCopyTaskMapper taskMapper;

    @Autowired
    private GoodsService goodsService;

    @Override
    public Integer createTask(Integer goodsId) {
        AiCopyTask task = new AiCopyTask();
        task.setGoodsId(goodsId);
        task.setStatus(0);
        taskMapper.insert(task);

        try {
            String content = goodsService.generateCopy(goodsId);
            taskMapper.markSuccess(task.getId(), content);
            return task.getId();
        } catch (RuntimeException e) {
            log.warn("文案任务生成失败, taskId={}, goodsId={}", task.getId(), goodsId, e);
            taskMapper.markFail(task.getId(), e.getMessage());
            throw e;
        }
    }

    @Override
    public AiCopyTask getTask(Integer taskId) {
        AiCopyTask task = taskMapper.selectById(taskId);
        if (task == null) {
            throw new BizException(ResultCode.NOT_FOUND);
        }
        return task;
    }
}