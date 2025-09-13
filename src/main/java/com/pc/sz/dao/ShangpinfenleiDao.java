package com.pc.sz.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.pc.sz.entity.ShangpinfenleiEntity;
import com.pc.sz.entity.view.ShangpinfenleiView;
import com.pc.sz.entity.vo.ShangpinfenleiVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 商品分类
 * 
 * @author 
 * @email 
 * @date 2025-04-07 19:06:44
 */
public interface ShangpinfenleiDao extends BaseMapper<ShangpinfenleiEntity> {
	
	List<ShangpinfenleiVO> selectListVO(@Param("ew") Wrapper<ShangpinfenleiEntity> wrapper);
	
	ShangpinfenleiVO selectVO(@Param("ew") Wrapper<ShangpinfenleiEntity> wrapper);
	
	List<ShangpinfenleiView> selectListView(@Param("ew") Wrapper<ShangpinfenleiEntity> wrapper);

	List<ShangpinfenleiView> selectListView(Pagination page, @Param("ew") Wrapper<ShangpinfenleiEntity> wrapper);

	
	ShangpinfenleiView selectView(@Param("ew") Wrapper<ShangpinfenleiEntity> wrapper);
	

}
