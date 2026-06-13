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
public interface OrderRepository {

    @Select("SELECT " +
    "oc.id AS oc_id, " +
    "oc.quantity AS oc_quantity, " +
    "oc.state AS oc_state, " +
    "u.id AS u_id, " +        
    "u.name AS u_name, " +
    "c.id AS c_id, " +          
    "c.name AS c_name, " +
    "a.id AS a_id, " +      
    "a.detailed_address AS a_detailed_address " +
    "FROM order_commodity oc " +
    "LEFT JOIN user u ON oc.user_id = u.id " +
    "LEFT JOIN commodity c ON oc.commodity_id = c.id " +
    "LEFT JOIN address a ON oc.address_id = a.id "+
    "WHERE oc.user_id=#{id}")
    @Results({
        @Result(property = "id", column = "oc_id"),
        @Result(property = "quantity", column = "oc_quantity"),
        @Result(property = "state", column = "oc_state"),
        @Result(property = "user", column = "u_id", 
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.UserRepository.findById")),
        @Result(property = "commodity", column = "c_id", 
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.CommodityRepository.findById")),
        @Result(property = "address", column = "a_id", 
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.AddressRepository.findById"))
    })
    List<OrderCommodity> findAll(int id);



    @Select("SELECT oc.id AS oc_id, oc.quantity AS oc_quantity, oc.state AS oc_state, " +
        "u.id AS u_id, u.name AS u_name, u.username AS u_username, " +
        "c.id AS c_id, c.name AS c_name, c.image_url AS c_image_url, " +
        "a.id AS a_id, a.detailed_address AS a_detailed_address " +
        "FROM order_commodity oc " +
        "LEFT JOIN user u ON oc.user_id = u.id " +
        "LEFT JOIN commodity c ON oc.commodity_id = c.id " +
        "LEFT JOIN address a ON oc.address_id = a.id " +
        "WHERE oc.user_id=#{id} and oc.state=#{state}")
@Results({
    @Result(property = "id", column = "oc_id"),
    @Result(property = "quantity", column = "oc_quantity"),
    @Result(property = "state", column = "oc_state"),
    @Result(property = "user", column = "u_id", 
            one = @One(select = "ru.vlsu.kpp.DemoApp.repository.UserRepository.findById")),
    @Result(property = "commodity", column = "c_id", 
            one = @One(select = "ru.vlsu.kpp.DemoApp.repository.CommodityRepository.findById")),
    @Result(property = "address", column = "a_id", 
            one = @One(select = "ru.vlsu.kpp.DemoApp.repository.AddressRepository.findById"))
})
    List<OrderCommodity> findByState(int id, String state);



    @Select("SELECT oc.id AS oc_id, oc.quantity AS oc_quantity, oc.state AS oc_state, " +
        "u.id AS u_id, u.name AS u_name, u.username AS u_username, " +
        "c.id AS c_id, c.name AS c_name, c.image_url AS c_image_url, " +
        "a.id AS a_id, a.detailed_address AS a_detailed_address " +
        "FROM order_commodity oc " +
        "LEFT JOIN user u ON oc.user_id = u.id " +
        "LEFT JOIN commodity c ON oc.commodity_id = c.id " +
        "LEFT JOIN address a ON oc.address_id = a.id " +
        "WHERE c.merchants_id = #{merchantsId}")
    @Results({
        @Result(property = "id", column = "oc_id"),
        @Result(property = "quantity", column = "oc_quantity"),
        @Result(property = "state", column = "oc_state"),
        @Result(property = "user", column = "u_id",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.UserRepository.findById")),
        @Result(property = "commodity", column = "c_id",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.CommodityRepository.findById")),
        @Result(property = "address", column = "a_id",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.AddressRepository.findById"))
    })
    List<OrderCommodity> findByMerchant(int merchantsId);

    @Select("SELECT oc.id AS oc_id, oc.quantity AS oc_quantity, oc.state AS oc_state, " +
        "u.id AS u_id, u.name AS u_name, u.username AS u_username, " +
        "c.id AS c_id, c.name AS c_name, c.image_url AS c_image_url, " +
        "a.id AS a_id, a.detailed_address AS a_detailed_address " +
        "FROM order_commodity oc " +
        "LEFT JOIN user u ON oc.user_id = u.id " +
        "LEFT JOIN commodity c ON oc.commodity_id = c.id " +
        "LEFT JOIN address a ON oc.address_id = a.id " +
        "WHERE c.merchants_id = #{merchantsId} AND oc.state = #{state}")
    @Results({
        @Result(property = "id", column = "oc_id"),
        @Result(property = "quantity", column = "oc_quantity"),
        @Result(property = "state", column = "oc_state"),
        @Result(property = "user", column = "u_id",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.UserRepository.findById")),
        @Result(property = "commodity", column = "c_id",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.CommodityRepository.findById")),
        @Result(property = "address", column = "a_id",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.AddressRepository.findById"))
    })
    List<OrderCommodity> findByMerchantAndState(int merchantsId, String state);

    @Select("SELECT oc.id AS oc_id, oc.quantity AS oc_quantity, oc.state AS oc_state, oc.commodity_id, oc.user_id, " +
        "u.id AS u_id, u.name AS u_name, u.username AS u_username, " +
        "c.id AS c_id, c.name AS c_name, c.image_url AS c_image_url, c.price AS c_price, c.merchants_id AS c_merchants_id, " +
        "a.id AS a_id, a.detailed_address AS a_detailed_address " +
        "FROM order_commodity oc " +
        "LEFT JOIN user u ON oc.user_id = u.id " +
        "LEFT JOIN commodity c ON oc.commodity_id = c.id " +
        "LEFT JOIN address a ON oc.address_id = a.id " +
        "WHERE oc.id = #{id}")
    @Results({
        @Result(property = "id", column = "oc_id"),
        @Result(property = "quantity", column = "oc_quantity"),
        @Result(property = "state", column = "oc_state"),
        @Result(property = "user", column = "u_id",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.UserRepository.findById")),
        @Result(property = "commodity", column = "c_id",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.CommodityRepository.findById")),
        @Result(property = "address", column = "a_id",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.AddressRepository.findById"))
    })
    OrderCommodity findById(int id);

    @Update("UPDATE order_commodity SET state = #{state} WHERE id = #{id}")
    void updateState(int id, String state);

    @Delete("DELETE FROM order_commodity WHERE id = #{id};")
    void deleteById(int id);

    @Insert("INSERT INTO order_commodity (quantity, state,commodity_id,user_id,address_id) VALUES (#{quantity}, #{state},#{commodityId},#{userId},#{addressId})")
    void create(int commodityId, String state, int quantity, int userId, int addressId);
}