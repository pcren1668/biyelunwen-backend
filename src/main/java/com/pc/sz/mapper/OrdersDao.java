package com.pc.sz.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pc.sz.entity.OrdersEntity;
import com.pc.sz.entity.view.OrdersView;
import com.pc.sz.entity.vo.OrdersVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 订单
 * 
 * @author 
 * @email 
 * @date 2025-04-07 19:06:44
 */
public interface OrdersDao extends BaseMapper<OrdersEntity> {

	List<OrdersVO> selectListVO(@Param(Constants.WRAPPER) Wrapper<OrdersEntity> wrapper);

	OrdersVO selectVO(@Param(Constants.WRAPPER) Wrapper<OrdersEntity> wrapper);

	List<OrdersView> selectListView(@Param(Constants.WRAPPER) Wrapper<OrdersEntity> wrapper);

	IPage<OrdersView> selectListView(Page<OrdersView> page, @Param(Constants.WRAPPER) Wrapper<OrdersEntity> wrapper);

	OrdersView selectView(@Param(Constants.WRAPPER) Wrapper<OrdersEntity> wrapper);

	List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params, @Param(Constants.WRAPPER) Wrapper<OrdersEntity> wrapper);

	List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params, @Param(Constants.WRAPPER) Wrapper<OrdersEntity> wrapper);

	List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params, @Param(Constants.WRAPPER) Wrapper<OrdersEntity> wrapper);
}