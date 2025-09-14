package com.pc.sz.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pc.sz.mapper.GouwushangchengDao;
import com.pc.sz.entity.GouwushangchengEntity;
import com.pc.sz.entity.view.GouwushangchengView;
import com.pc.sz.entity.vo.GouwushangchengVO;
import com.pc.sz.service.GouwushangchengService;
import com.pc.sz.utils.PageUtils;
import com.pc.sz.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("gouwushangchengService")
public class GouwushangchengServiceImpl extends ServiceImpl<GouwushangchengDao, GouwushangchengEntity> implements GouwushangchengService {

	@Override
	public PageUtils queryPage(Map<String, Object> params) {
		Page<GouwushangchengEntity> page = new Query<GouwushangchengEntity>(params).getPage();
		IPage<GouwushangchengEntity> result = this.page(page);
		return new PageUtils((Page<?>) result);
	}

	@Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<GouwushangchengEntity> wrapper) {
		Page<GouwushangchengView> page = new Query<GouwushangchengView>(params).getPage();
		IPage<GouwushangchengView> result = baseMapper.selectListView(page, wrapper);
		return new PageUtils((Page<?>) result);
	}


	@Override
	public List<GouwushangchengVO> selectListVO(Wrapper<GouwushangchengEntity> wrapper) {
		return baseMapper.selectListVO(wrapper);
	}

	@Override
	public GouwushangchengVO selectVO(Wrapper<GouwushangchengEntity> wrapper) {
		return baseMapper.selectVO(wrapper);
	}

	@Override
	public List<GouwushangchengView> selectListView(Wrapper<GouwushangchengEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GouwushangchengView selectView(Wrapper<GouwushangchengEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
}
