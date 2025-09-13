package com.pc.sz.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.pc.sz.entity.DiscussgouwushangchengEntity;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 购物商城评论表
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 *
 * @author
 * @email
 * @date 2025-04-07 19:06:45
 */
@TableName("discussgouwushangcheng")
public class DiscussgouwushangchengView extends DiscussgouwushangchengEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public DiscussgouwushangchengView() {
    }

    public DiscussgouwushangchengView(DiscussgouwushangchengEntity discussgouwushangchengEntity) {
        BeanUtils.copyProperties(this, discussgouwushangchengEntity);
    }
}
