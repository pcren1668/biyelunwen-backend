package com.pc.sz.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pc.sz.entity.ChargerecordEntity;
import com.pc.sz.entity.view.ChargerecordView;
import com.pc.sz.entity.vo.ChargerecordVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 充值记录表
 *
 * @author
 * @email
 * @date 2025-04-07 19:06:44
 */
public interface ChargerecordDao extends BaseMapper<ChargerecordEntity> {

    List<ChargerecordVO> selectListVO(@Param("ew") Wrapper<ChargerecordEntity> wrapper);

    ChargerecordVO selectVO(@Param("ew") Wrapper<ChargerecordEntity> wrapper);

    List<ChargerecordView> selectListView(@Param("ew") Wrapper<ChargerecordEntity> wrapper);

    IPage<ChargerecordView> selectListView(Page<ChargerecordView> page, Wrapper<ChargerecordEntity> wrapper);

    ChargerecordView selectView(@Param("ew") Wrapper<ChargerecordEntity> wrapper);

}
