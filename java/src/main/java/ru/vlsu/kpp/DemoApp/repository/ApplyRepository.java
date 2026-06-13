package ru.vlsu.kpp.DemoApp.repository;

import java.util.List;
import ru.vlsu.kpp.DemoApp.model.Apply;

import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ApplyRepository {
         
    @Select("Select * FROM apply WHERE merchants_id = #{id} and state = #{state};")   
    List<Apply> findAllByApply(String state,int id);

    @Select("Select * FROM apply WHERE merchants_id = #{id} ;")   
    List<Apply> findApplyAll(int id);

    @Select("Select * FROM apply WHERE  state = #{state} ;")   
    List<Apply> findAllByApply2(String state);

    @Select("Select * FROM apply;")   
    List<Apply> findApplyAll2();

    @Select("Select commodity_id FROM apply WHERE id = #{id};")   
    Integer findCommodity(int id);
    
    @Select("Select * FROM apply WHERE commodity_id = #{id};")   
    Integer findByCommodity(int id);

    @Select("Select * FROM apply WHERE id = #{id};")
    Apply findById(int id);

    @Select("Select merchants_id FROM apply WHERE id = #{id};")
    Integer findMerchants(int id);

    @Update("UPDATE apply SET commodity_id = #{commodityId} WHERE id = #{id}")
    void setCommodityId(int id, int commodityId);
    
    @Insert("INSERT INTO apply (name, price, state,type,image_url,merchants_id) VALUES (#{apply.name}, #{apply.price},'Unfinished',#{apply.type}, #{apply.image_url},#{id})")
    void create(Apply apply,int id);

    @Insert("INSERT INTO apply (name, price, state,type,image_url,commodity_id,merchants_id) VALUES (#{apply.name}, #{apply.price},'Unfinished',#{apply.type}, #{apply.image_url},#{apply.id},#{id})")
    void update(Apply apply,int id);

    @Delete("DELETE FROM apply WHERE id = #{id};")
    void deleteById(int id);

    @Delete("DELETE FROM apply WHERE commodity_id = #{id} and state='Unfinished';")
    void deleteByC_id(int id);

    @Update("update apply set state= 'Completed' where id=#{id} ")
    void Completed(int id);

    @Update("update apply set application_results= 'pass' where id=#{id} ")
    void pass(int id);

    @Update("update apply set application_results= 'reject' where id=#{id} ")
    void reject(int id);
}
