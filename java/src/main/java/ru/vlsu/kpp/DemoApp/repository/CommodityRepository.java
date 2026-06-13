package ru.vlsu.kpp.DemoApp.repository;

import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import ru.vlsu.kpp.DemoApp.model.*;

@Mapper
public interface CommodityRepository {


    @Select("SELECT * FROM commodity WHERE name LIKE CONCAT('%', #{name}, '%')")
       List<Commodity> search( String name);

    @Select("Select * FROM commodity")   
    List<Commodity> findAll();

    @Select("Select * FROM commodity where merchants_id = #{id}")   
    List<Commodity> findByM(int id);

    @Delete("DELETE FROM commodity WHERE id = #{id};")
    void deleteById(int id);

    @Select("Select * FROM commodity WHERE id = #{id};")
    Commodity findById(int id);

    @Insert("INSERT INTO commodity (name, price, image_url,merchants_id) VALUES (#{commodity.name}, #{commodity.price}, #{commodity.image_url},#{id})")
    void create(Commodity commodity,int id);

    @Update("UPDATE commodity SET name = #{name}, price = #{price}, image_url = #{image_url} WHERE id = #{id}")
    void update(Commodity commodity);

    @Select("SELECT merchants_id FROM commodity WHERE id = #{id}")
    int getMerchantsId(int id);
}
