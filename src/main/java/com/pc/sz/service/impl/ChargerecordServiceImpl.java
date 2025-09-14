package com.pc.sz.service.impl;



import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pc.sz.mapper.ChargerecordDao;
import com.pc.sz.entity.ChargerecordEntity;
import com.pc.sz.entity.view.ChargerecordView;
import com.pc.sz.entity.vo.ChargerecordVO;
import com.pc.sz.service.ChargerecordService;
import com.pc.sz.utils.PageUtils;
import com.pc.sz.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("chargerecordService")
public class ChargerecordServiceImpl extends ServiceImpl<ChargerecordDao, ChargerecordEntity> implements ChargerecordService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChargerecordEntity> page = new Query<ChargerecordEntity>(params).getPage();
        IPage<ChargerecordEntity> result = this.page(page);
        return new PageUtils((Page<?>) result);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChargerecordEntity> wrapper) {
        Page<ChargerecordView> page = new Query<ChargerecordView>(params).getPage();
        IPage<ChargerecordView> result = baseMapper.selectListView(page, wrapper);
        return new PageUtils((Page<?>) result);
 	}

    
    @Override
	public List<ChargerecordVO> selectListVO(Wrapper<ChargerecordEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ChargerecordVO selectVO(Wrapper<ChargerecordEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ChargerecordView> selectListView(Wrapper<ChargerecordEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChargerecordView selectView(Wrapper<ChargerecordEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
}
