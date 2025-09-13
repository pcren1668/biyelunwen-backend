package com.pc.sz.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.pc.sz.entity.DiscussgouwushangchengEntity;
import com.pc.sz.entity.view.DiscussgouwushangchengView;
import com.pc.sz.entity.vo.DiscussgouwushangchengVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 购物商城评论表
 * 
 * @author 
 * @email 
 * @date 2025-04-07 19:06:45
 */
public interface DiscussgouwushangchengDao extends BaseMapper<DiscussgouwushangchengEntity> {
	
	List<DiscussgouwushangchengVO> selectListVO(@Param("ew") Wrapper<DiscussgouwushangchengEntity> wrapper);
	
	DiscussgouwushangchengVO selectVO(@Param("ew") Wrapper<DiscussgouwushangchengEntity> wrapper);
	
	List<DiscussgouwushangchengView> selectListView(@Param("ew") Wrapper<DiscussgouwushangchengEntity> wrapper);

	List<DiscussgouwushangchengView> selectListView(Pagination page, @Param("ew") Wrapper<DiscussgouwushangchengEntity> wrapper);

	
	DiscussgouwushangchengView selectView(@Param("ew") Wrapper<DiscussgouwushangchengEntity> wrapper);
	

}
