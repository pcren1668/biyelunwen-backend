package com.pc.sz.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.pc.sz.entity.AddressEntity;
import com.pc.sz.entity.view.AddressView;
import com.pc.sz.entity.vo.AddressVO;
import com.pc.sz.utils.PageUtils;

import java.util.List;
import java.util.Map;


/**
 * 地址
 *
 * @author 
 * @email 
 * @date 2025-04-07 19:06:44
 */
public interface AddressService extends IService<AddressEntity> {

    IPage<AddressEntity> queryPage(Map<String, Object> params);
    
    List<AddressVO> selectListVO(Wrapper<AddressEntity> wrapper);

    AddressVO selectVO(Wrapper<AddressEntity> wrapper);

    List<AddressView> selectListView(Wrapper<AddressEntity> wrapper);

    AddressView selectView(Wrapper<AddressEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<AddressEntity> wrapper);
}
