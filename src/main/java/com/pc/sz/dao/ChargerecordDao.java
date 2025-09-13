package com.pc.sz.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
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

    List<ChargerecordView> selectListView(Pagination page, @Param("ew") Wrapper<ChargerecordEntity> wrapper);


    ChargerecordView selectView(@Param("ew") Wrapper<ChargerecordEntity> wrapper);


}
