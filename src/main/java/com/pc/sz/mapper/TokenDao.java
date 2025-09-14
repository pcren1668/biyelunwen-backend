
package com.pc.sz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pc.sz.entity.TokenEntity;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * token
 */
public interface TokenDao extends BaseMapper<TokenEntity> {
	
	List<TokenEntity> selectListView(@Param(Constants.WRAPPER) Wrapper<TokenEntity> wrapper);

	IPage<TokenEntity> selectListView(Page<TokenEntity> page, @Param(Constants.WRAPPER) Wrapper<TokenEntity> wrapper);
}