package com.lyj;

import com.lyj.controller.DeptController;
import com.lyj.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;


@SpringBootTest
@Slf4j
class TliasWebManagementApplicationTests {
    //注入IOC容器对象
    @Autowired
    private ApplicationContext applicationContext;

    @Test
    public void getBeanTest(){
        DeptController bean1 = (DeptController) applicationContext.getBean("deptController");
        log.info(bean1.toString());
        DeptController bean2 = (DeptController) applicationContext.getBean(DeptController.class);
        log.info(bean2.toString());
        DeptController bean3 = (DeptController) applicationContext.getBean("deptController", DeptController.class);
        log.info(bean3.toString());
    }

    @Test
    public void getOuterBeanTest(){
        Object bean1 = applicationContext.getBean("headerParser");
        log.info(bean1.toString());
        Object bean2 = applicationContext.getBean("headerGenerator");
        log.info(bean2.toString());
        Object bean3 =  applicationContext.getBean("tokenParser");
        log.info(bean3.toString());

    }

}
