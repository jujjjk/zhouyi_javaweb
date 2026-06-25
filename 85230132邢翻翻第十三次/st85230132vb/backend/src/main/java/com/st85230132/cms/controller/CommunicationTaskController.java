package com.st85230132.cms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.st85230132.cms.common.Result;
import com.st85230132.cms.entity.CommunicationTask;
import com.st85230132.cms.service.CommunicationTaskService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/task")
public class CommunicationTaskController {

    @Autowired
    private CommunicationTaskService taskService;

    @GetMapping("/list")
    public Result<Page<CommunicationTask>> list(@RequestParam(defaultValue = "1") int page,
                                                 @RequestParam(defaultValue = "10") int pageSize,
                                                 @RequestParam(required = false) Long customerId,
                                                 @RequestParam(required = false) Integer status,
                                                 HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        LambdaQueryWrapper<CommunicationTask> wrapper = new LambdaQueryWrapper<CommunicationTask>()
                .eq(CommunicationTask::getUserId, userId);
        if (customerId != null) {
            wrapper.eq(CommunicationTask::getCustomerId, customerId);
        }
        if (status != null) {
            wrapper.eq(CommunicationTask::getStatus, status);
        }
        wrapper.orderByDesc(CommunicationTask::getScheduledTime);
        Page<CommunicationTask> result = taskService.page(new Page<>(page, pageSize), wrapper);
        return Result.success(result);
    }

    @PostMapping
    public Result<Void> add(@RequestBody CommunicationTask task, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        task.setUserId(userId);
        taskService.save(task);
        return Result.success();
    }

    @PutMapping
    public Result<Void> update(@RequestBody CommunicationTask task, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        CommunicationTask exist = taskService.getById(task.getId());
        if (exist == null || !exist.getUserId().equals(userId)) {
            return Result.error("任务不存在");
        }
        task.setUserId(userId);
        taskService.updateById(task);
        return Result.success();
    }

    @PutMapping("/status/{id}")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestParam Integer status,
                                     HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        CommunicationTask task = taskService.getById(id);
        if (task == null || !task.getUserId().equals(userId)) {
            return Result.error("任务不存在");
        }
        task.setStatus(status);
        taskService.updateById(task);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        CommunicationTask exist = taskService.getById(id);
        if (exist == null || !exist.getUserId().equals(userId)) {
            return Result.error("任务不存在");
        }
        taskService.removeById(id);
        return Result.success();
    }
}
