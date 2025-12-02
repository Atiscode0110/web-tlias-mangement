package com.lyj.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/*
这是封装总记录数和查询数据的类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageBean {
    private long total;
    private List<Emp> rows;
}
