package com.pc.sz.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.pc.sz.entity.DiscussgouwushangchengEntity;
import com.pc.sz.entity.view.DiscussgouwushangchengView;
import com.pc.sz.entity.vo.DiscussgouwushangchengVO;
import com.pc.sz.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 购物商城评论表
 *
 * @author 
 * @email 
 * @date 2025-04-07 19:06:45
 */
public interface DiscussgouwushangchengService extends IService<DiscussgouwushangchengEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussgouwushangchengVO> selectListVO(Wrapper<DiscussgouwushangchengEntity> wrapper);
   	
   	DiscussgouwushangchengVO selectVO(@Param("ew") Wrapper<DiscussgouwushangchengEntity> wrapper);
   	
   	List<DiscussgouwushangchengView> selectListView(Wrapper<DiscussgouwushangchengEntity> wrapper);
   	
   	DiscussgouwushangchengView selectView(@Param("ew") Wrapper<DiscussgouwushangchengEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussgouwushangchengEntity> wrapper);
}