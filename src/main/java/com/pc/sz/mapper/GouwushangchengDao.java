package com.pc.sz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pc.sz.entity.GouwushangchengEntity;
import com.pc.sz.entity.view.GouwushangchengView;
import com.pc.sz.entity.vo.GouwushangchengVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 购物商城
 * 
 * @author 
 * @email 
 * @date 2025-04-07 19:06:44
 */
public interface GouwushangchengDao extends BaseMapper<GouwushangchengEntity> {

	List<GouwushangchengVO> selectListVO(@Param(Constants.WRAPPER) Wrapper<GouwushangchengEntity> wrapper);

	GouwushangchengVO selectVO(@Param(Constants.WRAPPER) Wrapper<GouwushangchengEntity> wrapper);

	List<GouwushangchengView> selectListView(@Param(Constants.WRAPPER) Wrapper<GouwushangchengEntity> wrapper);

	IPage<GouwushangchengView> selectListView(Page<GouwushangchengView> page, @Param(Constants.WRAPPER) Wrapper<GouwushangchengEntity> wrapper);

	GouwushangchengView selectView(@Param(Constants.WRAPPER) Wrapper<GouwushangchengEntity> wrapper);
}