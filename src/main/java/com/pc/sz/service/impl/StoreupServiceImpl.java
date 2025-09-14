package com.pc.sz.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pc.sz.mapper.StoreupDao;
import com.pc.sz.entity.StoreupEntity;
import com.pc.sz.entity.view.StoreupView;
import com.pc.sz.entity.vo.StoreupVO;
import com.pc.sz.service.StoreupService;
import com.pc.sz.utils.PageUtils;
import com.pc.sz.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("storeupService")
public class StoreupServiceImpl extends ServiceImpl<StoreupDao, StoreupEntity> implements StoreupService {

	@Override
	public PageUtils queryPage(Map<String, Object> params) {
		Page<StoreupEntity> page = new Query<StoreupEntity>(params).getPage();
		IPage<StoreupEntity> result = this.page(page);
		return new PageUtils((Page<?>) result);
	}

	@Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<StoreupEntity> wrapper) {
		Page<StoreupView> page = new Query<StoreupView>(params).getPage();
		IPage<StoreupView> result = baseMapper.selectListView(page, wrapper);
		return new PageUtils((Page<?>) result);
	}


	@Override
	public List<StoreupVO> selectListVO(Wrapper<StoreupEntity> wrapper) {
		return baseMapper.selectListVO(wrapper);
	}

	@Override
	public StoreupVO selectVO(Wrapper<StoreupEntity> wrapper) {
		return baseMapper.selectVO(wrapper);
	}

	@Override
	public List<StoreupView> selectListView(Wrapper<StoreupEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public StoreupView selectView(Wrapper<StoreupEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
}