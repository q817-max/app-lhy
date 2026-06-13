package ru.vlsu.kpp.DemoApp.repository;

import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.One;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import ru.vlsu.kpp.DemoApp.model.*;

@Mapper
public interface ComplaintRepository {

    @Insert("INSERT INTO complaint (complainant_id, merchant_id, order_id, reason, state) " +
            "VALUES (#{complainantId}, #{merchantId}, #{orderId}, #{reason}, 'Pending')")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void create(Complaint complaint);

    @Select("SELECT id, complainant_id AS complainantId, merchant_id AS merchantId, " +
            "order_id AS orderId, reason, state, created_at AS createdAt " +
            "FROM complaint ORDER BY id DESC")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "complainantId", column = "complainantId"),
        @Result(property = "merchantId", column = "merchantId"),
        @Result(property = "orderId", column = "orderId"),
        @Result(property = "reason", column = "reason"),
        @Result(property = "state", column = "state"),
        @Result(property = "complainant", column = "complainantId",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.UserRepository.findById")),
        @Result(property = "merchant", column = "merchantId",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.UserRepository.findById")),
        @Result(property = "order", column = "orderId",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.OrderRepository.findById"))
    })
    List<Complaint> findAll();

    @Select("SELECT id, complainant_id AS complainantId, merchant_id AS merchantId, " +
            "order_id AS orderId, reason, state, created_at AS createdAt " +
            "FROM complaint WHERE id = #{id}")
    @Results({
        @Result(property = "complainant", column = "complainantId",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.UserRepository.findById")),
        @Result(property = "merchant", column = "merchantId",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.UserRepository.findById")),
        @Result(property = "order", column = "orderId",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.OrderRepository.findById"))
    })
    Complaint findById(int id);

    @Select("SELECT id, complainant_id AS complainantId, merchant_id AS merchantId, " +
            "order_id AS orderId, reason, state, created_at AS createdAt " +
            "FROM complaint WHERE order_id = #{orderId}")
    @Results({
        @Result(property = "complainant", column = "complainantId",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.UserRepository.findById")),
        @Result(property = "merchant", column = "merchantId",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.UserRepository.findById")),
        @Result(property = "order", column = "orderId",
                one = @One(select = "ru.vlsu.kpp.DemoApp.repository.OrderRepository.findById"))
    })
    Complaint findByOrderId(int orderId);

    @Select("SELECT id, complainant_id AS complainantId, merchant_id AS merchantId, " +
            "order_id AS orderId, reason, state, created_at AS createdAt " +
            "FROM complaint WHERE merchant_id = #{merchantId}")
    List<Complaint> findByMerchantId(int merchantId);

    @Update("UPDATE complaint SET state = #{state} WHERE id = #{id}")
    void updateState(int id, String state);

    @Delete("DELETE FROM complaint WHERE id = #{id}")
    void deleteById(int id);

    @Delete("DELETE FROM complaint WHERE order_id = #{orderId}")
    void deleteByOrderId(int orderId);
}
