package com.pc.sz.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pc.sz.entity.StoreupEntity;
import com.pc.sz.entity.view.StoreupView;
import com.pc.sz.entity.vo.StoreupVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 收藏表
 * 
 * @author 
 * @email 
 * @date 2025-04-07 19:06:44
 */
public interface StoreupDao extends BaseMapper<StoreupEntity> {

	List<StoreupVO> selectListVO(@Param(Constants.WRAPPER) Wrapper<StoreupEntity> wrapper);

	StoreupVO selectVO(@Param(Constants.WRAPPER) Wrapper<StoreupEntity> wrapper);

	List<StoreupView> selectListView(@Param(Constants.WRAPPER) Wrapper<StoreupEntity> wrapper);

	IPage<StoreupView> selectListView(Page<StoreupView> page, @Param(Constants.WRAPPER) Wrapper<StoreupEntity> wrapper);

	StoreupView selectView(@Param(Constants.WRAPPER) Wrapper<StoreupEntity> wrapper);
}
