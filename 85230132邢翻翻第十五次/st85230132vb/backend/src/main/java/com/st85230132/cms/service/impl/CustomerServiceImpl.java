package com.st85230132.cms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.st85230132.cms.entity.Customer;
import com.st85230132.cms.mapper.CustomerMapper;
import com.st85230132.cms.service.CustomerService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer> implements CustomerService {

    @Override
    public Page<Customer> pageByUser(Long userId, String keyword, Long categoryId, int page, int pageSize) {
        LambdaQueryWrapper<Customer> wrapper = new LambdaQueryWrapper<Customer>()
                .eq(Customer::getUserId, userId);
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Customer::getName, keyword);
        }
        if (categoryId != null) {
            wrapper.eq(Customer::getCategoryId, categoryId);
        }
        wrapper.orderByDesc(Customer::getCreatedAt);
        return this.page(new Page<>(page, pageSize), wrapper);
    }

    @Override
    public List<Customer> searchByUser(Long userId, String keyword) {
        LambdaQueryWrapper<Customer> wrapper = new LambdaQueryWrapper<Customer>()
                .eq(Customer::getUserId, userId);
        applyKeywordSearch(wrapper, keyword);
        wrapper.orderByDesc(Customer::getCreatedAt);
        return this.list(wrapper);
    }

    @Override
    public List<Customer> searchAll(String keyword) {
        LambdaQueryWrapper<Customer> wrapper = new LambdaQueryWrapper<>();
        applyKeywordSearch(wrapper, keyword);
        wrapper.orderByDesc(Customer::getCreatedAt);
        return this.list(wrapper);
    }

    private void applyKeywordSearch(LambdaQueryWrapper<Customer> wrapper, String keyword) {
        if (!StringUtils.hasText(keyword)) return;
        wrapper.and(w -> {
            w.like(Customer::getName, keyword)
             .or().like(Customer::getPhone, keyword)
             .or().like(Customer::getEmail, keyword)
             .or().like(Customer::getCompany, keyword)
             .or().like(Customer::getAddress, keyword);
            try {
                w.or().eq(Customer::getId, Long.parseLong(keyword));
            } catch (NumberFormatException ignored) {}
        });
    }
}
