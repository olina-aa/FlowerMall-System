package com.flower.common;

import java.util.List;

/**
 * 分页结果封装
 * 用于列表查询返回：总条数、当前页数据、页码信息
 */
public class PageResult<T> {
    private long total;     // 总记录数
    private List<T> list;  // 当前页数据列表
    private int pageNum;   // 当前页码
    private int pageSize;  // 每页条数

    public PageResult(long total, List<T> list, int pageNum, int pageSize) {
        this.total = total;
        this.list = list;
        this.pageNum = pageNum;
        this.pageSize = pageSize;
    }

    // getter
    public long getTotal() { return total; }
    public List<T> getList() { return list; }
    public int getPageNum() { return pageNum; }
    public int getPageSize() { return pageSize; }
}
