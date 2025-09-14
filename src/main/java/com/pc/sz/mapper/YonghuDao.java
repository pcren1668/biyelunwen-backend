package com.pc.sz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pc.sz.entity.YonghuEntity;
import com.pc.sz.entity.view.YonghuView;
import com.pc.sz.entity.vo.YonghuVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 用户
 * 
 * @author 
 * @email 
 * @date 2025-04-07 19:06:43
 */
public interface YonghuDao extends BaseMapper<YonghuEntity> {

	List<YonghuVO> selectListVO(@Param(Constants.WRAPPER) Wrapper<YonghuEntity> wrapper);

	YonghuVO selectVO(@Param(Constants.WRAPPER) Wrapper<YonghuEntity> wrapper);

	List<YonghuView> selectListView(@Param(Constants.WRAPPER) Wrapper<YonghuEntity> wrapper);

	IPage<YonghuView> selectListView(Page<YonghuView> page, @Param(Constants.WRAPPER) Wrapper<YonghuEntity> wrapper);

	YonghuView selectView(@Param(Constants.WRAPPER) Wrapper<YonghuEntity> wrapper);
}