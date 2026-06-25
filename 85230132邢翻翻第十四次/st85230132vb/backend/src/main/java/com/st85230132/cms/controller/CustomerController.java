package com.st85230132.cms.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.st85230132.cms.common.Result;
import com.st85230132.cms.entity.Customer;
import com.st85230132.cms.service.CustomerService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    private Long getCurrentUserId(HttpServletRequest request) {
        return (Long) request.getAttribute("userId");
    }

    @GetMapping("/list")
    public Result<Page<Customer>> list(@RequestParam(defaultValue = "1") int page,
                                       @RequestParam(defaultValue = "10") int pageSize,
                                       @RequestParam(required = false) String name,
                                       @RequestParam(required = false) Long categoryId,
                                       HttpServletRequest request) {
        Long userId = getCurrentUserId(request);
        Page<Customer> result = customerService.pageByUser(userId, name, categoryId, page, pageSize);
        return Result.success(result);
    }

    @GetMapping("/search")
    public Result<List<Customer>> search(@RequestParam(required = false) String keyword,
                                          HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        List<Customer> result;
        if ("ADMIN".equals(role)) {
            result = customerService.searchAll(keyword);
        } else {
            Long userId = getCurrentUserId(request);
            result = customerService.searchByUser(userId, keyword);
        }
        return Result.success(result);
    }

    @GetMapping("/{id}")
    public Result<Customer> getById(@PathVariable Long id, HttpServletRequest request) {
        Long userId = getCurrentUserId(request);
        Customer customer = customerService.getById(id);
        if (customer == null || !customer.getUserId().equals(userId)) {
            return Result.error("客户不存在");
        }
        return Result.success(customer);
    }

    @PostMapping
    public Result<Void> add(@RequestBody Customer customer, HttpServletRequest request) {
        Long userId = getCurrentUserId(request);
        customer.setUserId(userId);
        customerService.save(customer);
        return Result.success();
    }

    @PutMapping
    public Result<Void> update(@RequestBody Customer customer, HttpServletRequest request) {
        Long userId = getCurrentUserId(request);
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
        Long userId = getCurrentUserId(request);
        Customer exist = customerService.getById(id);
        if (exist == null || !exist.getUserId().equals(userId)) {
            return Result.error("客户不存在");
        }
        customerService.removeById(id);
        return Result.success();
    }
}
