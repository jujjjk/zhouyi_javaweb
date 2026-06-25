package com.st85230132.cms.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("communication_task")
public class CommunicationTask {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long customerId;
    private Long userId;
    private String taskTitle;
    private String taskDescription;
    private LocalDateTime scheduledTime;
    private LocalDateTime reminderTime;
    private Integer status;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
