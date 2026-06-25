package com.st85230132.cms.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.st85230132.cms.entity.CommunicationLog;
import com.st85230132.cms.mapper.CommunicationLogMapper;
import com.st85230132.cms.service.CommunicationLogService;
import org.springframework.stereotype.Service;

@Service
public class CommunicationLogServiceImpl extends ServiceImpl<CommunicationLogMapper, CommunicationLog> implements CommunicationLogService {
}
