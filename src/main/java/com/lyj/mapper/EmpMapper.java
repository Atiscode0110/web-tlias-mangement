package com.lyj.mapper;

import com.lyj.pojo.Emp;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface EmpMapper {

//    //分页查询
//    @Select("select * from emp limit #{start},#{pageSize}")
//    List<Emp> page(@Param("start") Integer start,@Param("pageSize") Integer pageSize);
//
//    //查询总记录数
//    @Select("select count(*) from emp")
//    Long count();
//  @Select("select * from emp")
    List<Emp> list(@Param("name") String name, @Param("gender")Short gender,
                   @Param("begin")LocalDate begin, @Param("end")LocalDate end);

    void deleteByIds(@Param("ids") List<Integer> ids);

    void insert(Emp emp);

    @Select("select * from emp where id = #{id}")
    Emp selectById(@Param("id") Integer id);

    void update(Emp emp);
    @Select("select * from emp where username = #{username} and password = #{password}")
    Emp selectByUsernameAndPassword(@Param("username") String username, @Param("password") String password);

    @Delete("delete from emp where dept_id = #{id}")
    void deleteByDeptId(@Param("id") Integer id);
}
