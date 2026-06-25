package com.st85230132.cms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.st85230132.cms.entity.Customer;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface CustomerMapper extends BaseMapper<Customer> {
    /* @Select("SELECT * FROM user WHERE age > #{age1} AND status = #{status2}")
List<User> selectByAgeAndStatus(@Param("age1") Integer age,
                               @Param("status2") String status);*/

    @Select("select 123")
    String myFunction();
}
