package com.pc.sz.service;


import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.pc.sz.entity.ChargerecordEntity;
import com.pc.sz.entity.view.ChargerecordView;
import com.pc.sz.entity.vo.ChargerecordVO;
import com.pc.sz.utils.PageUtils;
import org.apache.ibatis.annotations.Param;


import java.util.List;
import java.util.Map;


/**
 * 充值记录表
 *
 * @author 
 * @email 
 * @date 2025-04-07 19:06:44
 */
public interface ChargerecordService extends IService<ChargerecordEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChargerecordVO> selectListVO(Wrapper<ChargerecordEntity> wrapper);
   	
   	ChargerecordVO selectVO(@Param("ew") Wrapper<ChargerecordEntity> wrapper);
   	
   	List<ChargerecordView> selectListView(Wrapper<ChargerecordEntity> wrapper);
   	
   	ChargerecordView selectView(@Param("ew") Wrapper<ChargerecordEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params, Wrapper<ChargerecordEntity> wrapper);
}

