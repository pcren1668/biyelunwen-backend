package com.pc.sz.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pc.sz.mapper.DiscussgouwushangchengDao;
import com.pc.sz.entity.DiscussgouwushangchengEntity;
import com.pc.sz.entity.view.DiscussgouwushangchengView;
import com.pc.sz.entity.vo.DiscussgouwushangchengVO;
import com.pc.sz.service.DiscussgouwushangchengService;
import com.pc.sz.utils.PageUtils;
import com.pc.sz.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("discussgouwushangchengService")
public class DiscussgouwushangchengServiceImpl extends ServiceImpl<DiscussgouwushangchengDao, DiscussgouwushangchengEntity> implements DiscussgouwushangchengService {

	@Override
	public PageUtils queryPage(Map<String, Object> params) {
		Page<DiscussgouwushangchengEntity> page = new Query<DiscussgouwushangchengEntity>(params).getPage();
		IPage<DiscussgouwushangchengEntity> result = this.page(page);
		return new PageUtils((Page<?>) result);
	}

	@Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussgouwushangchengEntity> wrapper) {
		Page<DiscussgouwushangchengView> page = new Query<DiscussgouwushangchengView>(params).getPage();
		IPage<DiscussgouwushangchengView> result = baseMapper.selectListView(page, wrapper);
		return new PageUtils((Page<?>) result);
	}


	@Override
	public List<DiscussgouwushangchengVO> selectListVO(Wrapper<DiscussgouwushangchengEntity> wrapper) {
		return baseMapper.selectListVO(wrapper);
	}

	@Override
	public DiscussgouwushangchengVO selectVO(Wrapper<DiscussgouwushangchengEntity> wrapper) {
		return baseMapper.selectVO(wrapper);
	}

	@Override
	public List<DiscussgouwushangchengView> selectListView(Wrapper<DiscussgouwushangchengEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussgouwushangchengView selectView(Wrapper<DiscussgouwushangchengEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
}
