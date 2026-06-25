package com.st85230132.cms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.st85230132.cms.common.Result;
import com.st85230132.cms.entity.Customer;
import com.st85230132.cms.service.CustomerService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("/list")
    public Result<Page<Customer>> list(@RequestParam(defaultValue = "1") int page,
                                       @RequestParam(defaultValue = "10") int pageSize,
                                       @RequestParam(required = false) String name,
                                       @RequestParam(required = false) Long categoryId,
                                       HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        LambdaQueryWrapper<Customer> wrapper = new LambdaQueryWrapper<Customer>()
                .eq(Customer::getUserId, userId);
        if (StringUtils.hasText(name)) {
            wrapper.like(Customer::getName, name);
        }
        if (categoryId != null) {
            wrapper.eq(Customer::getCategoryId, categoryId);
        }
        wrapper.orderByDesc(Customer::getCreatedAt);
        Page<Customer> result = customerService.page(new Page<>(page, pageSize), wrapper);
        return Result.success(result);
    }

    @GetMapping("/{id}")
    public Result<Customer> getById(@PathVariable Long id, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        Customer customer = customerService.getById(id);
        if (customer == null || !customer.getUserId().equals(userId)) {
            return Result.error("客户不存在");
        }
        return Result.success(customer);
    }

    @PostMapping
    public Result<Void> add(@RequestBody Customer customer, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        customer.setUserId(userId);
        customerService.save(customer);
        return Result.success();
    }

    @PutMapping
    public Result<Void> update(@RequestBody Customer customer, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        Customer exist = customerService.getById(customer.getId());
        if (exist == null || !exist.getUserId().equals(userId)) {
            return Result.error("客户不存在");
        }
        customer.setUserId(userId);
        customerService.updateById(customer);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        Customer exist = customerService.getById(id);
        if (exist == null || !exist.getUserId().equals(userId)) {
            return Result.error("客户不存在");
        }
        customerService.removeById(id);
        return Result.success();
    }
}
