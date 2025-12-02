package com.mapper;

import com.module.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
    @Select("select * from user where name=#{username}")
    public User getUserByName(@Param("username") String username);
    @Insert("insert into user (name,password,is_admin) values(#{username},#{password},#{is_admin})")
    public int insertUser(@Param("username")String username, @Param("password")String password, @Param("is_admin")boolean is_admin);
    @Update("update user set password=#{password} where name=#{username}")
    public int updatePasswordById(@Param("username") String username, @Param("password") String password);
    @Delete("delete from user where name=#{username}")
    public int deleteUserById(@Param("username") String username);
    @Select("select id from user where name=#{username}")
    public int getUserIdByUsername(@Param("username") String username);
    @Select("select * from user")
    public List<User> getUserList();
}
