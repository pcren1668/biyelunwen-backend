package com.pc.sz.mapper;


import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pc.sz.entity.CartEntity;
import com.pc.sz.entity.view.CartView;
import com.pc.sz.entity.vo.CartVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 购物车表
 * 
 * @author 
 * @email 
 * @date 2025-04-07 19:06:44
 */
public interface CartDao extends BaseMapper<CartEntity> {
	
	List<CartVO> selectListVO(@Param("ew") Wrapper<CartEntity> wrapper);
	
	CartVO selectVO(@Param("ew") Wrapper<CartEntity> wrapper);
	
	List<CartView> selectListView(@Param("ew") Wrapper<CartEntity> wrapper);

	IPage<CartView> selectListView(Page<CartView> page, Wrapper<CartEntity> wrapper);

	CartView selectView(@Param("ew") Wrapper<CartEntity> wrapper);
}
