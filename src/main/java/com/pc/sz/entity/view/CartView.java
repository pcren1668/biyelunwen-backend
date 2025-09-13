package com.pc.sz.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.pc.sz.entity.CartEntity;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;

/**
 * 购物车表
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 *
 * @author
 * @email
 * @date 2025-04-07 19:06:44
 */
@TableName("cart")
public class CartView extends CartEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public CartView() {
    }

    public CartView(CartEntity cartEntity) {
        BeanUtils.copyProperties(this, cartEntity);
    }
}
