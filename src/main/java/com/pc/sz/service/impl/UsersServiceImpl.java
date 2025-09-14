package com.pc.sz.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pc.sz.mapper.UsersDao;
import com.pc.sz.entity.UsersEntity;
import com.pc.sz.service.UsersService;
import com.pc.sz.utils.PageUtils;
import com.pc.sz.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 系统用户
 */
@Service("usersService")
public class UsersServiceImpl extends ServiceImpl<UsersDao, UsersEntity> implements UsersService {

	@Override
	public PageUtils queryPage(Map<String, Object> params) {
		Page<UsersEntity> page = new Query<UsersEntity>(params).getPage();
		IPage<UsersEntity> result = this.page(page);
		return new PageUtils((Page<?>) result);
	}

	@Override
	public List<UsersEntity> selectListView(Wrapper<UsersEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public PageUtils queryPage(Map<String, Object> params,
							   Wrapper<UsersEntity> wrapper) {
		Page<UsersEntity> page = new Query<UsersEntity>(params).getPage();
		IPage<UsersEntity> result = baseMapper.selectListView(page, wrapper);
		return new PageUtils((Page<?>) result);
	}
}