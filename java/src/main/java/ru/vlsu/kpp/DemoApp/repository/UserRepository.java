package ru.vlsu.kpp.DemoApp.repository;

import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import ru.vlsu.kpp.DemoApp.model.*;

@Mapper
public interface UserRepository  {
    @Select("SELECT * FROM user")   
    List<User> findAll();

    @Select("SELECT * FROM admin")   
    List<Admin> findAllAdmin();

    @Select("SELECT * FROM user WHERE username = #{username} AND password = #{password};")   
    User find(String username,String password);

    @Select("SELECT * FROM admin WHERE username = #{username} AND password = #{password};")   
    Admin adminLogin(String username,String password);

    @Select("SELECT * FROM user WHERE id=#{id}")   
    User findById(int id);

    @Select("SELECT * FROM admin WHERE id=#{id}")   
    Admin findByIdAdmin(int id);

    @Delete("DELETE FROM user WHERE id = #{id};")
    void deleteById(int id);

    @Insert("INSERT INTO user (name, username, password,telephone,balance) VALUES (#{name}, #{username}, #{password},#{telephone},0)")
    void create(String name,String username,String password,String telephone);

    @Update("UPDATE user SET name = #{name} , username= #{username} , password=#{password} , telephone=#{telephone} WHERE id = #{id}")
    void update(User user);

    @Update("UPDATE admin SET name = #{name} , username= #{username} , password=#{password}  WHERE id = #{id}")
    void adminUpdate(Admin admin);

    @Update("UPDATE user SET balance=balance-#{sum} WHERE id = #{id}")
    void buy(int id,int sum);

    @Update("UPDATE user SET balance=balance+#{sum} WHERE id = #{id}")
    void recharge(int id,int sum);

    @Update("UPDATE user SET balance=balance-#{sum} WHERE id = #{id}")
    void deductBalance(int id, int sum);

    @Select("SELECT * FROM user WHERE username = #{username} ;")  
    User findByUsername(String username);

    @Select("SELECT * FROM admin WHERE username = #{username} ;") 
    Admin findByUsernameAdmin(String username);
    
}
