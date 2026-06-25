package com.st85230132.cms.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.st85230132.cms.entity.CustomerCategory;
import com.st85230132.cms.mapper.CustomerCategoryMapper;
import com.st85230132.cms.service.CustomerCategoryService;
import org.springframework.stereotype.Service;

@Service
public class CustomerCategoryServiceImpl extends ServiceImpl<CustomerCategoryMapper, CustomerCategory> implements CustomerCategoryService {
}
