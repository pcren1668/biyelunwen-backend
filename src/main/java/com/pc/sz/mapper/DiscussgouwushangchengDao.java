package com.pc.sz.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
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

	List<DiscussgouwushangchengVO> selectListVO(@Param(Constants.WRAPPER) Wrapper<DiscussgouwushangchengEntity> wrapper);

	DiscussgouwushangchengVO selectVO(@Param(Constants.WRAPPER) Wrapper<DiscussgouwushangchengEntity> wrapper);

	List<DiscussgouwushangchengView> selectListView(@Param(Constants.WRAPPER) Wrapper<DiscussgouwushangchengEntity> wrapper);

	IPage<DiscussgouwushangchengView> selectListView(Page<DiscussgouwushangchengView> page, @Param(Constants.WRAPPER) Wrapper<DiscussgouwushangchengEntity> wrapper);

	DiscussgouwushangchengView selectView(@Param(Constants.WRAPPER) Wrapper<DiscussgouwushangchengEntity> wrapper);
}
