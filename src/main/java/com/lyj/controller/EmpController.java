package com.lyj.controller;

import com.lyj.anno.MyLog;
import com.lyj.pojo.Emp;
import com.lyj.pojo.PageBean;
import com.lyj.pojo.Result;
import com.lyj.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@RestController
@Slf4j
@RequestMapping("/emps")
public class EmpController {

    @Autowired
    private EmpService empService;

    @GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                            @RequestParam(defaultValue = "10")Integer pageSize,
                             String name, Short gender,
                            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                            @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate end) {


        PageBean emp = empService.findEmp(page, pageSize,name,gender,begin,end);
        return Result.success(emp);
    }

    @MyLog
    @DeleteMapping("/{ids}")
    public Result deleteByIds(@PathVariable List<Integer> ids) {
        empService.deleteByIds(ids);
        return Result.success();
    }

    @MyLog
    @PostMapping
    public Result save(@RequestBody Emp emp) {
        log.info("emp:{}", emp);
        empService.insert(emp);
        return Result.success();
    }

    //这个接口用来接收文件
//    @PostMapping("/upload")
//    public Result upload(@RequestParam("username") String name, Integer age, @RequestParam("image") MultipartFile file) {
//        log.info("name:{},age:{},image:{}", name, age, file);
//        return Result.success();
//    }
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("这是一个回显操作，id:{}", id);
        Emp emp = empService.selectById(id);
        return Result.success(emp);
    }

    @MyLog
    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改员工信息为:{}", emp);
        empService.update(emp);
        return Result.success();
    }
}
