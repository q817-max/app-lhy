package ru.vlsu.kpp.DemoApp.repository;

import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import ru.vlsu.kpp.DemoApp.model.*;

@Mapper
public interface MerchantsRepository {
    @Select("SELECT * FROM merchants WHERE username = #{username} AND password = #{password};")   
    Merchants find(String username,String password);

    @Select("SELECT * FROM merchants WHERE id=#{id}")   
    Merchants findById(int id);

    @Insert("INSERT INTO merchants (name, username, password) VALUES (#{name}, #{username}, #{password});")
    void create(Merchants merchants);

    @Update("UPDATE merchants SET name = #{name} , username= #{username} , password=#{password}  WHERE id = #{id}")
    void update(Merchants merchants);

    @Select("SELECT * FROM merchants")   
    List<Merchants> findAll();

    @Select("SELECT * FROM merchants WHERE username = #{username} ;")  
    Merchants findByUsername(String substring);
     
}