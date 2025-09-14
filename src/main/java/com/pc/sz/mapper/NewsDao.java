package com.pc.sz.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pc.sz.entity.NewsEntity;
import com.pc.sz.entity.view.NewsView;
import com.pc.sz.entity.vo.NewsVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 通知公告
 * 
 * @author 
 * @email 
 * @date 2025-04-07 19:06:44
 */
public interface NewsDao extends BaseMapper<NewsEntity> {

	List<NewsVO> selectListVO(@Param(Constants.WRAPPER) Wrapper<NewsEntity> wrapper);

	NewsVO selectVO(@Param(Constants.WRAPPER) Wrapper<NewsEntity> wrapper);

	List<NewsView> selectListView(@Param(Constants.WRAPPER) Wrapper<NewsEntity> wrapper);

	IPage<NewsView> selectListView(Page<NewsView> page, @Param(Constants.WRAPPER) Wrapper<NewsEntity> wrapper);

	NewsView selectView(@Param(Constants.WRAPPER) Wrapper<NewsEntity> wrapper);
}
