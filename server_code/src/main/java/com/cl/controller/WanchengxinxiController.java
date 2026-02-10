package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;

import com.cl.entity.WanchengxinxiEntity;
import com.cl.entity.view.WanchengxinxiView;

import com.cl.service.WanchengxinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 完成信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-26 11:08:37
 */
@RestController
@RequestMapping("/wanchengxinxi")
public class WanchengxinxiController {
    @Autowired
    private WanchengxinxiService wanchengxinxiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,WanchengxinxiEntity wanchengxinxi,
                                                                                                                                                        HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                                                                            if(tableName.equals("yonghu")) {
                    wanchengxinxi.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                            EntityWrapper<WanchengxinxiEntity> ew = new EntityWrapper<WanchengxinxiEntity>();
                                                                                                                                                                                                                                            
        
        
        PageUtils page = wanchengxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wanchengxinxi), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,WanchengxinxiEntity wanchengxinxi,
		HttpServletRequest request){
        EntityWrapper<WanchengxinxiEntity> ew = new EntityWrapper<WanchengxinxiEntity>();

		PageUtils page = wanchengxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wanchengxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( WanchengxinxiEntity wanchengxinxi){
       	EntityWrapper<WanchengxinxiEntity> ew = new EntityWrapper<WanchengxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( wanchengxinxi, "wanchengxinxi")); 
        return R.ok().put("data", wanchengxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(WanchengxinxiEntity wanchengxinxi){
        EntityWrapper< WanchengxinxiEntity> ew = new EntityWrapper< WanchengxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( wanchengxinxi, "wanchengxinxi")); 
		WanchengxinxiView wanchengxinxiView =  wanchengxinxiService.selectView(ew);
		return R.ok("查询完成信息成功").put("data", wanchengxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        WanchengxinxiEntity wanchengxinxi = wanchengxinxiService.selectById(id);
		wanchengxinxi = wanchengxinxiService.selectView(new EntityWrapper<WanchengxinxiEntity>().eq("id", id));
        return R.ok().put("data", wanchengxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        WanchengxinxiEntity wanchengxinxi = wanchengxinxiService.selectById(id);
		wanchengxinxi = wanchengxinxiService.selectView(new EntityWrapper<WanchengxinxiEntity>().eq("id", id));
        return R.ok().put("data", wanchengxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody WanchengxinxiEntity wanchengxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(wanchengxinxi);
        wanchengxinxiService.insert(wanchengxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody WanchengxinxiEntity wanchengxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(wanchengxinxi);
        wanchengxinxiService.insert(wanchengxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody WanchengxinxiEntity wanchengxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(wanchengxinxi);
        wanchengxinxiService.updateById(wanchengxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        wanchengxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
