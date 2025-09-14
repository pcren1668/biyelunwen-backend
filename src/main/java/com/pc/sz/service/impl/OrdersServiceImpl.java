package com.pc.sz.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pc.sz.mapper.OrdersDao;
import com.pc.sz.entity.OrdersEntity;
import com.pc.sz.entity.view.OrdersView;
import com.pc.sz.entity.vo.OrdersVO;
import com.pc.sz.service.OrdersService;
import com.pc.sz.utils.PageUtils;
import com.pc.sz.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("ordersService")
public class OrdersServiceImpl extends ServiceImpl<OrdersDao, OrdersEntity> implements OrdersService {

	@Override
	public PageUtils queryPage(Map<String, Object> params) {
		Page<OrdersEntity> page = new Query<OrdersEntity>(params).getPage();
		IPage<OrdersEntity> result = this.page(page);
		return new PageUtils((Page<?>) result);
	}

	@Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<OrdersEntity> wrapper) {
		Page<OrdersView> page = new Query<OrdersView>(params).getPage();
		IPage<OrdersView> result = baseMapper.selectListView(page, wrapper);
		return new PageUtils((Page<?>) result);
	}


	@Override
	public List<OrdersVO> selectListVO(Wrapper<OrdersEntity> wrapper) {
		return baseMapper.selectListVO(wrapper);
	}

	@Override
	public OrdersVO selectVO(Wrapper<OrdersEntity> wrapper) {
		return baseMapper.selectVO(wrapper);
	}

	@Override
	public List<OrdersView> selectListView(Wrapper<OrdersEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public OrdersView selectView(Wrapper<OrdersEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

	@Override
	public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<OrdersEntity> wrapper) {
		return baseMapper.selectValue(params, wrapper);
	}

	@Override
	public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<OrdersEntity> wrapper) {
		return baseMapper.selectTimeStatValue(params, wrapper);
	}

	@Override
	public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<OrdersEntity> wrapper) {
		return baseMapper.selectGroup(params, wrapper);
	}
}