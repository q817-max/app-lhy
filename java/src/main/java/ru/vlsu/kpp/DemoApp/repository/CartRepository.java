package ru.vlsu.kpp.DemoApp.repository;

import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.One;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import ru.vlsu.kpp.DemoApp.model.*;
@Mapper
public interface CartRepository {
    
    @Select("SELECT * FROM cart_commodity WHERE user_id = #{id}")
    @Results({
        @Result(property = "commodity", column = "commodity_id",
            one = @One(select = "ru.vlsu.kpp.DemoApp.repository.CommodityRepository.findById"))
    })
    List<CartCommodity> findAll(int id);

    @Select("SELECT EXISTS(SELECT 1 FROM cart_commodity WHERE commodity_id=#{commodityId});")   
    int findCommodity(int commodityId);

    @Delete("DELETE FROM cart_commodity WHERE id = #{id};")
    void deleteById(int id);

    @Insert("INSERT INTO cart_commodity (quantity,commodity_id,user_id) VALUES (#{quantity}, #{commodityId},#{userId})")
    void create(int commodityId,int quantity,int userId);

    @Update("update cart_commodity set quantity=quantity+#{quantity} where commodity_id=#{commodityId}")
    void add(int commodityId,int quantity);

}
