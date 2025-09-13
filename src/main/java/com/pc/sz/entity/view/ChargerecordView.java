package com.pc.sz.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.pc.sz.entity.ChargerecordEntity;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 充值记录表
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 *
 * @author
 * @email
 * @date 2025-04-07 19:06:44
 */
@TableName("chargerecord")
public class ChargerecordView extends ChargerecordEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public ChargerecordView() {
    }

    public ChargerecordView(ChargerecordEntity chargerecordEntity) {
        BeanUtils.copyProperties(this, chargerecordEntity);
    }
}
