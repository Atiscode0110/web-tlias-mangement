package com.lyj.controller;

import com.lyj.anno.MyLog;
import com.lyj.pojo.Dept;
import com.lyj.pojo.Result;
import com.lyj.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Insert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/depts")
public class DeptController {
    @Autowired
    private DeptService deptService;

    //查询全部
    @GetMapping
    public Result list(){
        log.info("查询全部部门数据");
        List<Dept> deptList = deptService.list();
        return Result.success(deptList);
    }

    //根据id删除
    @MyLog
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id){
        log.info("删除数据根据{}",id);
        deptService.deleteById(id);
        return Result.success();
    }

    @MyLog
    @PostMapping
    public Result add(@RequestBody Dept dept){
        log.info("增加部门{}",dept);
        deptService.insert(dept);
        return Result.success();
    }
}
