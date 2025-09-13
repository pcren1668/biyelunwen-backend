package com.pc.sz.controller;

import com.pc.sz.annotation.IgnoreAuth;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.pc.sz.entity.DiscussgouwushangchengEntity;
import com.pc.sz.entity.view.DiscussgouwushangchengView;
import com.pc.sz.service.DiscussgouwushangchengService;
import com.pc.sz.utils.DeSensUtil;
import com.pc.sz.utils.MPUtil;
import com.pc.sz.utils.PageUtils;
import com.pc.sz.utils.R;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * 购物商城评论表
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-07 19:06:45
 */
@RestController
@RequestMapping("/discussgouwushangcheng")
public class DiscussgouwushangchengController {
    @Autowired
    private DiscussgouwushangchengService discussgouwushangchengService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscussgouwushangchengEntity discussgouwushangcheng,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<DiscussgouwushangchengEntity> ew = new EntityWrapper<DiscussgouwushangchengEntity>();


        //查询结果
		PageUtils page = discussgouwushangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussgouwushangcheng), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DiscussgouwushangchengEntity discussgouwushangcheng, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<DiscussgouwushangchengEntity> ew = new EntityWrapper<DiscussgouwushangchengEntity>();

        //查询结果
		PageUtils page = discussgouwushangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussgouwushangcheng), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscussgouwushangchengEntity discussgouwushangcheng){
       	EntityWrapper<DiscussgouwushangchengEntity> ew = new EntityWrapper<DiscussgouwushangchengEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discussgouwushangcheng, "discussgouwushangcheng")); 
        return R.ok().put("data", discussgouwushangchengService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussgouwushangchengEntity discussgouwushangcheng){
        EntityWrapper< DiscussgouwushangchengEntity> ew = new EntityWrapper< DiscussgouwushangchengEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discussgouwushangcheng, "discussgouwushangcheng")); 
		DiscussgouwushangchengView discussgouwushangchengView =  discussgouwushangchengService.selectView(ew);
		return R.ok("查询购物商城评论表成功").put("data", discussgouwushangchengView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscussgouwushangchengEntity discussgouwushangcheng = discussgouwushangchengService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussgouwushangcheng,deSens);
        return R.ok().put("data", discussgouwushangcheng);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscussgouwushangchengEntity discussgouwushangcheng = discussgouwushangchengService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussgouwushangcheng,deSens);
        return R.ok().put("data", discussgouwushangcheng);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscussgouwushangchengEntity discussgouwushangcheng, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussgouwushangcheng);
        discussgouwushangchengService.insert(discussgouwushangcheng);
        return R.ok().put("data",discussgouwushangcheng.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscussgouwushangchengEntity discussgouwushangcheng, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussgouwushangcheng);
        discussgouwushangchengService.insert(discussgouwushangcheng);
        return R.ok().put("data",discussgouwushangcheng.getId());
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscussgouwushangchengEntity discussgouwushangcheng = discussgouwushangchengService.selectOne(new EntityWrapper<DiscussgouwushangchengEntity>().eq("", username));
        return R.ok().put("data", discussgouwushangcheng);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscussgouwushangchengEntity discussgouwushangcheng, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussgouwushangcheng);
        //全部更新
        discussgouwushangchengService.updateById(discussgouwushangcheng);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discussgouwushangchengService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscussgouwushangchengEntity discussgouwushangcheng, HttpServletRequest request,String pre){
        EntityWrapper<DiscussgouwushangchengEntity> ew = new EntityWrapper<DiscussgouwushangchengEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        // 组装参数
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");

		PageUtils page = discussgouwushangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussgouwushangcheng), params), params));
        return R.ok().put("data", page);
    }








}
