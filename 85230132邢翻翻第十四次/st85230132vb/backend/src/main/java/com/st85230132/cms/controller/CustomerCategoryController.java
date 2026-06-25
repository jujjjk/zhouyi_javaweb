package com.st85230132.cms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.st85230132.cms.common.Result;
import com.st85230132.cms.entity.CustomerCategory;
import com.st85230132.cms.service.CustomerCategoryService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CustomerCategoryController {

    @Autowired
    private CustomerCategoryService categoryService;

    @GetMapping("/list")
    public Result<List<CustomerCategory>> list(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        List<CustomerCategory> list = categoryService.list(
                new LambdaQueryWrapper<CustomerCategory>()
                        .eq(CustomerCategory::getUserId, userId)
                        .orderByDesc(CustomerCategory::getCreatedAt));
        return Result.success(list);
    }

    @PostMapping
    public Result<Void> add(@RequestBody CustomerCategory category, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        category.setUserId(userId);
        categoryService.save(category);
        return Result.success();
    }

    @PutMapping
    public Result<Void> update(@RequestBody CustomerCategory category, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        CustomerCategory exist = categoryService.getById(category.getId());
        if (exist == null || !exist.getUserId().equals(userId)) {
            return Result.error("分类不存在");
        }
        exist.setCategoryName(category.getCategoryName());
        categoryService.updateById(exist);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        CustomerCategory exist = categoryService.getById(id);
        if (exist == null || !exist.getUserId().equals(userId)) {
            return Result.error("分类不存在");
        }
        categoryService.removeById(id);
        return Result.success();
    }
}
