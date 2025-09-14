package com.pc.sz.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pc.sz.mapper.NewstypeDao;
import com.pc.sz.entity.NewstypeEntity;
import com.pc.sz.entity.view.NewstypeView;
import com.pc.sz.entity.vo.NewstypeVO;
import com.pc.sz.service.NewstypeService;
import com.pc.sz.utils.PageUtils;
import com.pc.sz.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("newstypeService")
public class NewstypeServiceImpl extends ServiceImpl<NewstypeDao, NewstypeEntity> implements NewstypeService {

	@Override
	public PageUtils queryPage(Map<String, Object> params) {
		Page<NewstypeEntity> page = new Query<NewstypeEntity>(params).getPage();
		IPage<NewstypeEntity> result = this.page(page);
		return new PageUtils((Page<?>) result);
	}

	@Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<NewstypeEntity> wrapper) {
		Page<NewstypeView> page = new Query<NewstypeView>(params).getPage();
		IPage<NewstypeView> result = baseMapper.selectListView(page, wrapper);
		return new PageUtils((Page<?>) result);
	}


	@Override
	public List<NewstypeVO> selectListVO(Wrapper<NewstypeEntity> wrapper) {
		return baseMapper.selectListVO(wrapper);
	}

	@Override
	public NewstypeVO selectVO(Wrapper<NewstypeEntity> wrapper) {
		return baseMapper.selectVO(wrapper);
	}

	@Override
	public List<NewstypeView> selectListView(Wrapper<NewstypeEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public NewstypeView selectView(Wrapper<NewstypeEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
}
