package com.pc.sz.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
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
	
	List<GouwushangchengVO> selectListVO(@Param("ew") Wrapper<GouwushangchengEntity> wrapper);
	
	GouwushangchengVO selectVO(@Param("ew") Wrapper<GouwushangchengEntity> wrapper);
	
	List<GouwushangchengView> selectListView(@Param("ew") Wrapper<GouwushangchengEntity> wrapper);

	List<GouwushangchengView> selectListView(Pagination page, @Param("ew") Wrapper<GouwushangchengEntity> wrapper);

	
	GouwushangchengView selectView(@Param("ew") Wrapper<GouwushangchengEntity> wrapper);
	

}
