
package com.pc.sz.service;


import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.pc.sz.entity.ConfigEntity;
import com.pc.sz.utils.PageUtils;

import java.util.Map;


/**
 * 系统用户
 */
public interface ConfigService extends IService<ConfigEntity> {
	PageUtils queryPage(Map<String, Object> params, Wrapper<ConfigEntity> wrapper);
}
