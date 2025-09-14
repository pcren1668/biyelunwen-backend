package com.pc.sz.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pc.sz.mapper.AddressDao;
import com.pc.sz.entity.AddressEntity;
import com.pc.sz.entity.view.AddressView;
import com.pc.sz.entity.vo.AddressVO;
import com.pc.sz.service.AddressService;
import com.pc.sz.utils.PageUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("addressService")
public class AddressServiceImpl extends ServiceImpl<AddressDao, AddressEntity> implements AddressService {

    @Override
    public IPage<AddressEntity> queryPage(Map<String, Object> params) {
        Page<AddressEntity> page = new Page<>(1, 10); // 默认分页参数
        // 如果需要使用 Query 工具类，请确保其也已适配新版本
        // Page<AddressEntity> page = new Query<AddressEntity>(params).getPage();

        IPage<AddressEntity> result = this.page(page);
        return result;
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<AddressEntity> wrapper) {
        // 如果需要使用 Query 工具类，请确保其也已适配新版本
        // Page<AddressView> page = new Query<AddressView>(params).getPage();
        Page<AddressView> page = new Page<>(1, 10); // 默认分页参数

        IPage<AddressView> result = baseMapper.selectListView(page, wrapper);
        return new PageUtils((Page<?>) result);
 	}

    
    @Override
	public List<AddressVO> selectListVO(Wrapper<AddressEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public AddressVO selectVO(Wrapper<AddressEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<AddressView> selectListView(Wrapper<AddressEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public AddressView selectView(Wrapper<AddressEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
}
