package com.st85230132.cms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.st85230132.cms.entity.Customer;

import java.util.List;

public interface CustomerService extends IService<Customer> {
    Page<Customer> pageByUser(Long userId, String keyword, Long categoryId, int page, int pageSize);
    List<Customer> searchByUser(Long userId, String keyword);
    List<Customer> searchAll(String keyword);
}
