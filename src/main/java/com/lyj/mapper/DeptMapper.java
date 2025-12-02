package com.lyj.mapper;

import com.lyj.pojo.Dept;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Mapper
public interface DeptMapper {
    public List<Dept> list();

    void deleteById(Integer id);

    void insert(Dept dept);
}
