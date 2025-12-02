package com.lyj.controller;

import com.lyj.pojo.Emp;
import com.lyj.pojo.Result;
import com.lyj.service.EmpService;
import com.lyj.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
@Slf4j
public class LoginController {
    @Autowired
    private EmpService empService;

    @PostMapping("/login")
    public Result login(@RequestBody Emp emp){
        log.info("用户登录{}",emp);
        Emp e = empService.selectByUsernameAndPassword(emp);
        if(e!=null){
            HashMap<String,Object> claims = new HashMap<>() ;
            claims.put("id",e.getId());
            claims.put("username",e.getUsername());
            claims.put("name",e.getName());
            String jwt = JwtUtils.generateJwt(claims);
            Claims parseJWT = JwtUtils.parseJWT(jwt);
            System.out.println(parseJWT);
            return Result.success(jwt);
        }
        return Result.error("用户名或密码错误");
    }

}
