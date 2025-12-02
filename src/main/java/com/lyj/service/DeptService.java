package com.lyj.service;

import com.lyj.pojo.Dept;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DeptService {


    List<Dept> list();

    void deleteById( Integer id);

    void insert( Dept dept);
}
