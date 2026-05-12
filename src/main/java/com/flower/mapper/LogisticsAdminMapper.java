package com.flower.mapper;

import com.flower.entity.LogisticsWaybill;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 物流商管理员 Mapper
 * 功能：查询自己物流商下的所有物流工单
 */
public interface LogisticsAdminMapper {

    /**
     * 分页查询当前物流商的所有物流单
     */
    @Select({
            "<script>",
            "SELECT * FROM logistics_waybill ",
            "WHERE logistics_id = #{logisticsId} ",
            "<if test='status != null'>AND logistics_status = #{status}</if>",
            "<if test='courierId != null'>AND courier_id = #{courierId}</if>",
            "<if test='startTime != null'>AND create_time >= #{startTime}</if>",
            "<if test='endTime != null'>AND create_time &lt;= #{endTime}</if>",
            "ORDER BY create_time DESC ",
            "LIMIT #{offset}, #{size}",
            "</script>"
    })
    List<LogisticsWaybill> selectLogisticsAdminList(
            @Param("logisticsId") Long logisticsId,
            @Param("status") Integer status,
            @Param("courierId") Long courierId,
            @Param("startTime") String startTime,
            @Param("endTime") String endTime,
            @Param("offset") int offset,
            @Param("size") int size
    );

    /**
     * 统计总数
     */
    @Select({
            "<script>",
            "SELECT COUNT(*) FROM logistics_waybill ",
            "WHERE logistics_id = #{logisticsId} ",
            "<if test='status != null'>AND logistics_status = #{status}</if>",
            "<if test='courierId != null'>AND courier_id = #{courierId}</if>",
            "<if test='startTime != null'>AND create_time >= #{startTime}</if>",
            "<if test='endTime != null'>AND create_time &lt;= #{endTime}</if>",
            "</script>"
    })
    long countLogisticsAdmin(
            @Param("logisticsId") Long logisticsId,
            @Param("status") Integer status,
            @Param("courierId") Long courierId,
            @Param("startTime") String startTime,
            @Param("endTime") String endTime
    );
}
