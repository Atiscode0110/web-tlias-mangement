package com.lyj.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.lyj.mapper.EmpMapper;
import com.lyj.pojo.Emp;
import com.lyj.pojo.PageBean;
import com.lyj.service.EmpService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;

    @Override
    public PageBean findEmp(Integer page, Integer pageSize, String name, Short gender,
                            LocalDate begin, LocalDate end)
    {
        //第一步 设置分页参数
        PageHelper.startPage(page, pageSize);

        //执行查询
        List<Emp> empList = empMapper.list(name,gender,begin,end);
        Page<Emp> p = (Page<Emp>) empList;

        //封装bean对象
        PageBean pageBean = new PageBean(p.getTotal(),p.getResult());
//        int start = (page-1)*pageSize;
//        pageBean.setRows(empMapper.page(start, pageSize));
//        pageBean.setTotal(empMapper.count());
        return pageBean;
    }

    @Override
    public void deleteByIds(List<Integer> ids) {
        empMapper.deleteByIds(ids);
    }

    @Override
    public void insert(Emp emp) {

        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.insert(emp);
    }

    @Override
    public Emp selectById(Integer id) {
        Emp emp = empMapper.selectById(id);
        return emp;
    }

    @Override
    public void update(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);
    }

    @Override
    public Emp selectByUsernameAndPassword(Emp emp) {
        String username=emp.getUsername();
        String password = emp.getPassword();
        Emp e = empMapper.selectByUsernameAndPassword(username,password);
        return e;
    }

}
