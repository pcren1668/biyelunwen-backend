package com.pc.sz.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pc.sz.mapper.CartDao;
import com.pc.sz.entity.CartEntity;
import com.pc.sz.entity.view.CartView;
import com.pc.sz.entity.vo.CartVO;
import com.pc.sz.service.CartService;
import com.pc.sz.utils.PageUtils;
import com.pc.sz.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("cartService")
public class CartServiceImpl extends ServiceImpl<CartDao, CartEntity> implements CartService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CartEntity> page = new Query<CartEntity>(params).getPage();
        IPage<CartEntity> result = this.page(page);
        return new PageUtils((Page<?>) result);
    }

    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<CartEntity> wrapper) {
        Page<CartView> page = new Query<CartView>(params).getPage();
        IPage<CartView> cartViewIPage = baseMapper.selectListView(page, wrapper);
        return new PageUtils((Page<?>) cartViewIPage);
 	}

    
    @Override
	public List<CartVO> selectListVO(Wrapper<CartEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public CartVO selectVO(Wrapper<CartEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<CartView> selectListView(Wrapper<CartEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CartView selectView(Wrapper<CartEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
}
