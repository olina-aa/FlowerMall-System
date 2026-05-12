package com.flower.mapper;

import com.flower.entity.LogisticsWaybill;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 商家端物流Mapper
 * 功能：商家只能查询自己店铺订单的物流信息
 */
public interface MerchantLogisticsMapper {

    /**
     * 分页查询商家自己的物流单
     * 关联 order 表，确保只能看到自己店铺的订单
     */
    @Select({
            "<script>",
            "SELECT w.* FROM logistics_waybill w ",
            "JOIN `order` o ON w.order_id = o.order_id ",
            "WHERE o.merchant_id = #{merchantId} ",
            "<if test='status != null'>AND w.logistics_status = #{status}</if>",
            "<if test='startTime != null'>AND w.create_time >= #{startTime}</if>",
            "<if test='endTime != null'>AND w.create_time &lt;= #{endTime}</if>",
            "ORDER BY w.create_time DESC ",
            "LIMIT #{offset}, #{size}",
            "</script>"
    })
    List<LogisticsWaybill> selectMerchantLogisticsList(
            @Param("merchantId") Long merchantId,
            @Param("status") Integer status,
            @Param("startTime") String startTime,
            @Param("endTime") String endTime,
            @Param("offset") int offset,
            @Param("size") int size
    );

    /**
     * 统计商家自己的物流单总数（用于分页）
     */
    @Select({
            "<script>",
            "SELECT COUNT(*) FROM logistics_waybill w ",
            "JOIN `order` o ON w.order_id = o.order_id ",
            "WHERE o.merchant_id = #{merchantId} ",
            "<if test='status != null'>AND w.logistics_status = #{status}</if>",
            "<if test='startTime != null'>AND w.create_time >= #{startTime}</if>",
            "<if test='endTime != null'>AND w.create_time &lt;= #{endTime}</if>",
            "</script>"
    })
    long countMerchantLogistics(
            @Param("merchantId") Long merchantId,
            @Param("status") Integer status,
            @Param("startTime") String startTime,
            @Param("endTime") String endTime
    );
}
