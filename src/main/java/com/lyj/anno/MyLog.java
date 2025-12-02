package com.lyj.anno;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

//这个注解就是控制什么时候生效，我选择运行时生效
@Retention(RetentionPolicy.RUNTIME)

//这个注解控制生效的目标是什么，我选择加在方法上
@Target(ElementType.METHOD)

//下面的注解里什么也不用写
public @interface MyLog {

}
