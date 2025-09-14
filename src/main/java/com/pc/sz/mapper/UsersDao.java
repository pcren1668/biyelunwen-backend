
package com.pc.sz.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pc.sz.entity.UsersEntity;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户
 */
public interface UsersDao extends BaseMapper<UsersEntity> {

	List<UsersEntity> selectListView(@Param(Constants.WRAPPER) Wrapper<UsersEntity> wrapper);

	IPage<UsersEntity> selectListView(Page<UsersEntity> page, @Param(Constants.WRAPPER) Wrapper<UsersEntity> wrapper);
}
