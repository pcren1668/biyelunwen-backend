package com.pc.sz.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pc.sz.mapper.NewsDao;
import com.pc.sz.entity.NewsEntity;
import com.pc.sz.entity.view.NewsView;
import com.pc.sz.entity.vo.NewsVO;
import com.pc.sz.service.NewsService;
import com.pc.sz.utils.PageUtils;
import com.pc.sz.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("newsService")
public class NewsServiceImpl extends ServiceImpl<NewsDao, NewsEntity> implements NewsService {

	@Override
	public PageUtils queryPage(Map<String, Object> params) {
		Page<NewsEntity> page = new Query<NewsEntity>(params).getPage();
		IPage<NewsEntity> result = this.page(page);
		return new PageUtils((Page<?>) result);
	}

	@Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<NewsEntity> wrapper) {
		Page<NewsView> page = new Query<NewsView>(params).getPage();
		IPage<NewsView> result = baseMapper.selectListView(page, wrapper);
		return new PageUtils((Page<?>) result);
	}


	@Override
	public List<NewsVO> selectListVO(Wrapper<NewsEntity> wrapper) {
		return baseMapper.selectListVO(wrapper);
	}

	@Override
	public NewsVO selectVO(Wrapper<NewsEntity> wrapper) {
		return baseMapper.selectVO(wrapper);
	}

	@Override
	public List<NewsView> selectListView(Wrapper<NewsEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public NewsView selectView(Wrapper<NewsEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
}
