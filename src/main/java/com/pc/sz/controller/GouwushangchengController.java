package com.pc.sz.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.pc.sz.annotation.IgnoreAuth;
import com.pc.sz.entity.GouwushangchengEntity;
import com.pc.sz.entity.OrdersEntity;
import com.pc.sz.entity.view.GouwushangchengView;
import com.pc.sz.service.GouwushangchengService;
import com.pc.sz.service.OrdersService;
import com.pc.sz.service.StoreupService;
import com.pc.sz.utils.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.*;

/**
 * 购物商城
 * 后端接口
 * @author
 * @email
 * @date 2025-04-07 19:06:44
 */
@RestController
@RequestMapping("/gouwushangcheng")
public class GouwushangchengController {
    @Autowired
    private GouwushangchengService gouwushangchengService;

    @Autowired
    private StoreupService storeupService;

    @Autowired
    private OrdersService ordersService;

    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,GouwushangchengEntity gouwushangcheng,
                  @RequestParam(required = false) Double pricestart,
                  @RequestParam(required = false) Double priceend,
                  HttpServletRequest request){
        //设置查询条件
        QueryWrapper<GouwushangchengEntity> wrapper = new QueryWrapper<GouwushangchengEntity>();
        if(pricestart!=null) wrapper.ge("price", pricestart);
        if(priceend!=null) wrapper.le("price", priceend);

        //查询结果
        PageUtils page = gouwushangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(wrapper, gouwushangcheng), params), params));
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
    public R list(@RequestParam Map<String, Object> params,GouwushangchengEntity gouwushangcheng,
                  @RequestParam(required = false) Double pricestart,
                  @RequestParam(required = false) Double priceend,
                  HttpServletRequest request){
        //设置查询条件
        QueryWrapper<GouwushangchengEntity> wrapper = new QueryWrapper<GouwushangchengEntity>();
        if(pricestart!=null) wrapper.ge("price", pricestart);
        if(priceend!=null) wrapper.le("price", priceend);

        //查询结果
        PageUtils page = gouwushangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(wrapper, gouwushangcheng), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( GouwushangchengEntity gouwushangcheng){
        QueryWrapper<GouwushangchengEntity> wrapper = new QueryWrapper<GouwushangchengEntity>();
        wrapper.allEq(MPUtil.allEQMapPre( gouwushangcheng, "gouwushangcheng"));
        return R.ok().put("data", gouwushangchengService.selectListView(wrapper));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(GouwushangchengEntity gouwushangcheng){
        QueryWrapper<GouwushangchengEntity> wrapper = new QueryWrapper<GouwushangchengEntity>();
        wrapper.allEq(MPUtil.allEQMapPre( gouwushangcheng, "gouwushangcheng"));
        GouwushangchengView gouwushangchengView =  gouwushangchengService.selectView(wrapper);
        return R.ok("查询购物商城成功").put("data", gouwushangchengView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        GouwushangchengEntity gouwushangcheng = gouwushangchengService.getById(id);
        if(null==gouwushangcheng.getClicknum()){
            gouwushangcheng.setClicknum(0);
        }
        gouwushangcheng.setClicknum(gouwushangcheng.getClicknum()+1);
        gouwushangchengService.updateById(gouwushangcheng);
        gouwushangcheng = gouwushangchengService.selectView(new QueryWrapper<GouwushangchengEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(gouwushangcheng,deSens);
        return R.ok().put("data", gouwushangcheng);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        GouwushangchengEntity gouwushangcheng = gouwushangchengService.getById(id);
        if(null==gouwushangcheng.getClicknum()){
            gouwushangcheng.setClicknum(0);
        }
        gouwushangcheng.setClicknum(gouwushangcheng.getClicknum()+1);
        gouwushangchengService.updateById(gouwushangcheng);
        gouwushangcheng = gouwushangchengService.selectView(new QueryWrapper<GouwushangchengEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(gouwushangcheng,deSens);
        return R.ok().put("data", gouwushangcheng);
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody GouwushangchengEntity gouwushangcheng, HttpServletRequest request){
        //ValidatorUtils.validateEntity(gouwushangcheng);
        gouwushangchengService.save(gouwushangcheng);
        return R.ok().put("data",gouwushangcheng.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody GouwushangchengEntity gouwushangcheng, HttpServletRequest request){
        //ValidatorUtils.validateEntity(gouwushangcheng);
        gouwushangchengService.save(gouwushangcheng);
        return R.ok().put("data",gouwushangcheng.getId());
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody GouwushangchengEntity gouwushangcheng, HttpServletRequest request){
        //ValidatorUtils.validateEntity(gouwushangcheng);
        //全部更新
        gouwushangchengService.updateById(gouwushangcheng);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        gouwushangchengService.removeByIds(Arrays.asList(ids));
        return R.ok();
    }

    /**
     * 前台智能排序
     */
    @IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,GouwushangchengEntity gouwushangcheng, HttpServletRequest request,String pre){
        QueryWrapper<GouwushangchengEntity> wrapper = new QueryWrapper<GouwushangchengEntity>();
        wrapper.eq("onshelves","1");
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
        params.put("sort", "clicknum");
        params.put("order", "desc");

        PageUtils page = gouwushangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(wrapper, gouwushangcheng), params), params));
        return R.ok().put("data", page);
    }

    /**
     * 协同算法（基于用户的协同算法）
     */
    @RequestMapping("/autoSort2")
    public R autoSort2(@RequestParam Map<String, Object> params,GouwushangchengEntity gouwushangcheng, HttpServletRequest request){
        String userId = request.getSession().getAttribute("userId").toString();
        Integer limit = params.get("limit")==null?10:Integer.parseInt(params.get("limit").toString());
        // 查询订单数据
        List<OrdersEntity> orders = ordersService.list(new QueryWrapper<OrdersEntity>());
        Map<String, Map<String, Double>> ratings = new HashMap<>();
        if(orders!=null && orders.size()>0) {
            for(OrdersEntity o : orders) {
                Map<String, Double> userRatings = null;
                if(ratings.containsKey(o.getUserid().toString())) {
                    userRatings = ratings.get(o.getUserid().toString());
                } else {
                    userRatings = new HashMap<>();
                    ratings.put(o.getUserid().toString(), userRatings);
                }
                if(userRatings.containsKey(o.getGoodid().toString())) {
                    userRatings.put(o.getGoodid().toString(), userRatings.get(o.getGoodid().toString())+1.0);
                } else {
                    userRatings.put(o.getGoodid().toString(), 1.0);
                }

            }
        }
        // 创建协同过滤对象
        UserBasedCollaborativeFiltering filter = new UserBasedCollaborativeFiltering(ratings);

        // 为指定用户推荐物品
        String targetUser = userId;
        int numRecommendations = limit;
        List<String> recommendations = filter.recommendItems(targetUser, numRecommendations);

        // 输出推荐结果
        System.out.println("Recommendations for " + targetUser + ":");
        for (String item : recommendations) {
            System.out.println(item);
        }

        QueryWrapper<GouwushangchengEntity> wrapper = new QueryWrapper<GouwushangchengEntity>();
        wrapper.in("id", recommendations);
        wrapper.eq("onshelves","1");
        if(recommendations!=null && recommendations.size()>0 && recommendations.size()>0) {
            wrapper.last("order by FIELD(id, "+String.join(",", recommendations)+")");
        }

        // 根据协同结果查询结果并返回
        PageUtils page = gouwushangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(wrapper, gouwushangcheng), params), params));
        List<GouwushangchengEntity> pageList = (List<GouwushangchengEntity>)page.getList();
        if(recommendations!=null && recommendations.size()>0 && pageList.size()<limit) {
            int toAddNum = limit-pageList.size();
            wrapper = new QueryWrapper<GouwushangchengEntity>();
            wrapper.notIn("id", recommendations);
            wrapper.orderByDesc("id");
            wrapper.last("limit "+toAddNum);
            pageList.addAll(gouwushangchengService.list(wrapper));
        } else if(pageList.size()>limit) {
            pageList = pageList.subList(0, limit);
        }
        page.setList(pageList);

        return R.ok().put("data", page);
    }
}
