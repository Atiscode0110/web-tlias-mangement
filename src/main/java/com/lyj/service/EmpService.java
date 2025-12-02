package com.lyj.service;

import com.lyj.mapper.EmpMapper;
import com.lyj.pojo.Emp;
import com.lyj.pojo.PageBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public interface EmpService {
    PageBean findEmp(Integer page, Integer pageSize, String name,
                     Short gender, LocalDate begin, LocalDate end);

    void deleteByIds(List<Integer> ids);

    void insert(Emp emp);

    Emp selectById(Integer id);

    void update(Emp emp);

    Emp selectByUsernameAndPassword(Emp emp);
}
