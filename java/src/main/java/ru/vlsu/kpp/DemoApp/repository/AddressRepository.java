package ru.vlsu.kpp.DemoApp.repository;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import ru.vlsu.kpp.DemoApp.model.*;

@Mapper
public interface AddressRepository {
    @Select("SELECT * FROM address  WHERE user_id=#{id}")   
    List<Address> findAll(int id);

    @Select("SELECT * FROM address WHERE id = #{id};")
    Address findById(int id);

    @Select("SELECT id FROM address WHERE user_id=#{userId} AND default_selection=1 ORDER BY id DESC LIMIT 1;")   
    Integer findByUser(int userId);

    @Delete("DELETE FROM address WHERE id = #{id};")
    void deleteById(int id);

    @Insert("INSERT INTO address (name,telephone,default_selection,detailed_address,user_id) VALUES (#{address.name},#{address.telephone},#{address.default_selection},#{address.detailed_address},#{userId})")
    void create(Address address,int userId);

    @Update("update address set name=#{name} , telephone=#{telephone} , detailed_address=#{detailed_address}  where id=#{id}")
    void update(Address address);

    @Update("update address set default_selection= 0 where id=#{id}")
    void detailed0(int id);

    @Update("update address set default_selection= 1 where id=#{id}")
    void detailed1(int id);
}
