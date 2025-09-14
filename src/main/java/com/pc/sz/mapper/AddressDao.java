package com.pc.sz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pc.sz.entity.AddressEntity;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.pc.sz.entity.view.AddressView;
import com.pc.sz.entity.vo.AddressVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 地址
 * 
 * @author 
 * @email 
 * @date 2025-04-07 19:06:44
 */
public interface AddressDao extends BaseMapper<AddressEntity> {

    List<AddressVO> selectListVO(@Param(Constants.WRAPPER) Wrapper<AddressEntity> wrapper);

    AddressVO selectVO(@Param(Constants.WRAPPER) Wrapper<AddressEntity> wrapper);

    List<AddressView> selectListView(@Param(Constants.WRAPPER) Wrapper<AddressEntity> wrapper);

    IPage<AddressView> selectListView(Page<AddressView> page, @Param(Constants.WRAPPER) Wrapper<AddressEntity> wrapper);

    AddressView selectView(@Param(Constants.WRAPPER) Wrapper<AddressEntity> wrapper);
}
