package com.pc.sz.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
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

	List<ShangpinfenleiVO> selectListVO(@Param(Constants.WRAPPER) Wrapper<ShangpinfenleiEntity> wrapper);

	ShangpinfenleiVO selectVO(@Param(Constants.WRAPPER) Wrapper<ShangpinfenleiEntity> wrapper);

	List<ShangpinfenleiView> selectListView(@Param(Constants.WRAPPER) Wrapper<ShangpinfenleiEntity> wrapper);

	IPage<ShangpinfenleiView> selectListView(Page<ShangpinfenleiView> page, @Param(Constants.WRAPPER) Wrapper<ShangpinfenleiEntity> wrapper);

	ShangpinfenleiView selectView(@Param(Constants.WRAPPER) Wrapper<ShangpinfenleiEntity> wrapper);
}
