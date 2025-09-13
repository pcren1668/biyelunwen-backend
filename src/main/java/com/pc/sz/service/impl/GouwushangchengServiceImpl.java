package com.pc.sz.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.pc.sz.dao.GouwushangchengDao;
import com.pc.sz.entity.GouwushangchengEntity;
import com.pc.sz.entity.view.GouwushangchengView;
import com.pc.sz.entity.vo.GouwushangchengVO;
import com.pc.sz.service.GouwushangchengService;
import com.pc.sz.utils.PageUtils;
import com.pc.sz.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("gouwushangchengService")
public class GouwushangchengServiceImpl extends ServiceImpl<GouwushangchengDao, GouwushangchengEntity> implements GouwushangchengService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<GouwushangchengEntity> page = this.selectPage(
                new Query<GouwushangchengEntity>(params).getPage(),
                new EntityWrapper<GouwushangchengEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<GouwushangchengEntity> wrapper) {
		  Page<GouwushangchengView> page =new Query<GouwushangchengView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<GouwushangchengVO> selectListVO(Wrapper<GouwushangchengEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public GouwushangchengVO selectVO(Wrapper<GouwushangchengEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<GouwushangchengView> selectListView(Wrapper<GouwushangchengEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GouwushangchengView selectView(Wrapper<GouwushangchengEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
