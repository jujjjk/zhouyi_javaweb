package com.st85230132.cms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.st85230132.cms.common.Result;
import com.st85230132.cms.entity.CommunicationLog;
import com.st85230132.cms.service.CommunicationLogService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/log")
public class CommunicationLogController {

    @Autowired
    private CommunicationLogService logService;

    @GetMapping("/list")
    public Result<Page<CommunicationLog>> list(@RequestParam(defaultValue = "1") int page,
                                                @RequestParam(defaultValue = "10") int pageSize,
                                                @RequestParam Long customerId,
                                                HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        Page<CommunicationLog> result = logService.page(new Page<>(page, pageSize),
                new LambdaQueryWrapper<CommunicationLog>()
                        .eq(CommunicationLog::getUserId, userId)
                        .eq(CommunicationLog::getCustomerId, customerId)
                        .orderByDesc(CommunicationLog::getCommunicationTime));
        return Result.success(result);
    }

    @PostMapping
    public Result<Void> add(@RequestBody CommunicationLog log, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        log.setUserId(userId);
        logService.save(log);
        return Result.success();
    }

    @PutMapping
    public Result<Void> update(@RequestBody CommunicationLog log, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        CommunicationLog exist = logService.getById(log.getId());
        if (exist == null || !exist.getUserId().equals(userId)) {
            return Result.error("日志不存在");
        }
        log.setUserId(userId);
        logService.updateById(log);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        CommunicationLog exist = logService.getById(id);
        if (exist == null || !exist.getUserId().equals(userId)) {
            return Result.error("日志不存在");
        }
        logService.removeById(id);
        return Result.success();
    }
}
