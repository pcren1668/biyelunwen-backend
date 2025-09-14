package com.pc.sz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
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

	List<NewstypeVO> selectListVO(@Param(Constants.WRAPPER) Wrapper<NewstypeEntity> wrapper);

	NewstypeVO selectVO(@Param(Constants.WRAPPER) Wrapper<NewstypeEntity> wrapper);

	List<NewstypeView> selectListView(@Param(Constants.WRAPPER) Wrapper<NewstypeEntity> wrapper);

	IPage<NewstypeView> selectListView(Page<NewstypeView> page, @Param(Constants.WRAPPER) Wrapper<NewstypeEntity> wrapper);

	NewstypeView selectView(@Param(Constants.WRAPPER) Wrapper<NewstypeEntity> wrapper);
}
