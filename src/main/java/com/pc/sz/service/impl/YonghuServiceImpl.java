package com.pc.sz.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pc.sz.mapper.YonghuDao;
import com.pc.sz.entity.YonghuEntity;
import com.pc.sz.entity.view.YonghuView;
import com.pc.sz.entity.vo.YonghuVO;
import com.pc.sz.service.YonghuService;
import com.pc.sz.utils.PageUtils;
import com.pc.sz.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("yonghuService")
public class YonghuServiceImpl extends ServiceImpl<YonghuDao, YonghuEntity> implements YonghuService {

	@Override
	public PageUtils queryPage(Map<String, Object> params) {
		Page<YonghuEntity> page = new Query<YonghuEntity>(params).getPage();
		IPage<YonghuEntity> result = this.page(page);
		return new PageUtils((Page<?>) result);
	}

	@Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YonghuEntity> wrapper) {
		Page<YonghuView> page = new Query<YonghuView>(params).getPage();
		IPage<YonghuView> result = baseMapper.selectListView(page, wrapper);
		return new PageUtils((Page<?>) result);
	}


	@Override
	public List<YonghuVO> selectListVO(Wrapper<YonghuEntity> wrapper) {
		return baseMapper.selectListVO(wrapper);
	}

	@Override
	public YonghuVO selectVO(Wrapper<YonghuEntity> wrapper) {
		return baseMapper.selectVO(wrapper);
	}

	@Override
	public List<YonghuView> selectListView(Wrapper<YonghuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YonghuView selectView(Wrapper<YonghuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
}