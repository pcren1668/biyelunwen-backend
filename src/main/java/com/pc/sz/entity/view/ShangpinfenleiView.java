package com.pc.sz.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.pc.sz.entity.ShangpinfenleiEntity;
import org.springframework.beans.BeanUtils;
import java.io.Serializable;

/**
 * 商品分类
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 *
 * @author
 * @email
 * @date 2025-04-07 19:06:44
 */
@TableName("shangpinfenlei")
public class ShangpinfenleiView extends ShangpinfenleiEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public ShangpinfenleiView() {
    }

    public ShangpinfenleiView(ShangpinfenleiEntity shangpinfenleiEntity) {
        BeanUtils.copyProperties(this, shangpinfenleiEntity);
    }
}
