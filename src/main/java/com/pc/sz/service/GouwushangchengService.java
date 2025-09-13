package com.pc.sz.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.pc.sz.entity.GouwushangchengEntity;
import com.pc.sz.entity.view.GouwushangchengView;
import com.pc.sz.entity.vo.GouwushangchengVO;
import com.pc.sz.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 购物商城
 *
 * @author 
 * @email 
 * @date 2025-04-07 19:06:44
 */
public interface GouwushangchengService extends IService<GouwushangchengEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GouwushangchengVO> selectListVO(Wrapper<GouwushangchengEntity> wrapper);
   	
   	GouwushangchengVO selectVO(@Param("ew") Wrapper<GouwushangchengEntity> wrapper);
   	
   	List<GouwushangchengView> selectListView(Wrapper<GouwushangchengEntity> wrapper);
   	
   	GouwushangchengView selectView(@Param("ew") Wrapper<GouwushangchengEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params, Wrapper<GouwushangchengEntity> wrapper);
}

