package com.flower.logistics.mapper;

import com.flower.logistics.entity.LogisticsWaybill;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface LogisticsWaybillMapper {
    // 新增物流工单
    @Insert("INSERT INTO logistics_waybill(order_id,waybill_no,logistics_id,courier_id," +
            "receiver_name,receiver_phone,receiver_address,sender_name,sender_phone,sender_address," +
            "order_type,logistics_status,create_time,update_time) " +
            "VALUES(#{orderId},#{waybillNo},#{logisticsId},#{courierId}," +
            "#{receiverName},#{receiverPhone},#{receiverAddress},#{senderName},#{senderPhone},#{senderAddress}," +
            "#{orderType},#{logisticsStatus},NOW(),NOW())")
    int insertWaybill(LogisticsWaybill waybill);

    // 根据id查询
    @Select("SELECT * FROM logistics_waybill WHERE waybill_id = #{waybillId}")
    LogisticsWaybill selectById(Long waybillId);

    // 查询全部工单
    @Select("SELECT * FROM logistics_waybill ORDER BY create_time DESC")
    List<LogisticsWaybill> selectAll();

    // 根据物流商id查工单
    @Select("SELECT * FROM logistics_waybill WHERE logistics_id = #{logisticsId} ORDER BY create_time DESC")
    List<LogisticsWaybill> selectByLogisticsId(Long logisticsId);

    // 根据商家关联订单查（商家看自己）
    @Select("SELECT lw.* FROM logistics_waybill lw " +
            "LEFT JOIN `order` o ON lw.order_id = o.order_id " +
            "WHERE o.merchant_id = #{merchantId} ORDER BY lw.create_time DESC")
    List<LogisticsWaybill> selectByMerchantId(Long merchantId);

    // 修改工单
    @Update("UPDATE logistics_waybill SET logistics_id=#{logisticsId},courier_id=#{courierId}," +
            "logistics_status=#{logisticsStatus},update_time=NOW() WHERE waybill_id=#{waybillId}")
    int updateWaybill(LogisticsWaybill waybill);

    // 删除工单
    @Delete("DELETE FROM logistics_waybill WHERE waybill_id = #{waybillId}")
    int deleteById(Long waybillId);
}
