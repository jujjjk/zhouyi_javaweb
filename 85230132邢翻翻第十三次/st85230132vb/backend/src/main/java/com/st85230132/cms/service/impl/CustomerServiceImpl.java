package com.st85230132.cms.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.st85230132.cms.entity.Customer;
import com.st85230132.cms.mapper.CustomerMapper;
import com.st85230132.cms.service.CustomerService;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer> implements CustomerService {
}
