package com.pc.sz.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.pc.sz.entity.NewstypeEntity;
import com.pc.sz.entity.view.NewstypeView;
import com.pc.sz.entity.vo.NewstypeVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 通知公告分类
 * 
 * @author 
 * @email 
 * @date 2025-04-07 19:06:44
 */
public interface NewstypeDao extends BaseMapper<NewstypeEntity> {
	
	List<NewstypeVO> selectListVO(@Param("ew") Wrapper<NewstypeEntity> wrapper);
	
	NewstypeVO selectVO(@Param("ew") Wrapper<NewstypeEntity> wrapper);
	
	List<NewstypeView> selectListView(@Param("ew") Wrapper<NewstypeEntity> wrapper);

	List<NewstypeView> selectListView(Pagination page, @Param("ew") Wrapper<NewstypeEntity> wrapper);

	
	NewstypeView selectView(@Param("ew") Wrapper<NewstypeEntity> wrapper);
	

}
