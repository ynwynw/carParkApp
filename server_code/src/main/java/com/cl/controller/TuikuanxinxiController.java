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

import com.cl.entity.TuikuanxinxiEntity;
import com.cl.entity.view.TuikuanxinxiView;

import com.cl.service.TuikuanxinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 退款信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-26 11:08:37
 */
@RestController
@RequestMapping("/tuikuanxinxi")
public class TuikuanxinxiController {
    @Autowired
    private TuikuanxinxiService tuikuanxinxiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,TuikuanxinxiEntity tuikuanxinxi,
                                                                                                                                                                                HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                                                                            if(tableName.equals("yonghu")) {
                    tuikuanxinxi.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                    EntityWrapper<TuikuanxinxiEntity> ew = new EntityWrapper<TuikuanxinxiEntity>();
                                                                                                                                                                                                                                                                                    
        
        
        PageUtils page = tuikuanxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, tuikuanxinxi), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,TuikuanxinxiEntity tuikuanxinxi,
		HttpServletRequest request){
        EntityWrapper<TuikuanxinxiEntity> ew = new EntityWrapper<TuikuanxinxiEntity>();

		PageUtils page = tuikuanxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, tuikuanxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( TuikuanxinxiEntity tuikuanxinxi){
       	EntityWrapper<TuikuanxinxiEntity> ew = new EntityWrapper<TuikuanxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( tuikuanxinxi, "tuikuanxinxi")); 
        return R.ok().put("data", tuikuanxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(TuikuanxinxiEntity tuikuanxinxi){
        EntityWrapper< TuikuanxinxiEntity> ew = new EntityWrapper< TuikuanxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( tuikuanxinxi, "tuikuanxinxi")); 
		TuikuanxinxiView tuikuanxinxiView =  tuikuanxinxiService.selectView(ew);
		return R.ok("查询退款信息成功").put("data", tuikuanxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        TuikuanxinxiEntity tuikuanxinxi = tuikuanxinxiService.selectById(id);
		tuikuanxinxi = tuikuanxinxiService.selectView(new EntityWrapper<TuikuanxinxiEntity>().eq("id", id));
        return R.ok().put("data", tuikuanxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        TuikuanxinxiEntity tuikuanxinxi = tuikuanxinxiService.selectById(id);
		tuikuanxinxi = tuikuanxinxiService.selectView(new EntityWrapper<TuikuanxinxiEntity>().eq("id", id));
        return R.ok().put("data", tuikuanxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody TuikuanxinxiEntity tuikuanxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(tuikuanxinxi);
        tuikuanxinxiService.insert(tuikuanxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody TuikuanxinxiEntity tuikuanxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(tuikuanxinxi);
        tuikuanxinxiService.insert(tuikuanxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody TuikuanxinxiEntity tuikuanxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(tuikuanxinxi);
        tuikuanxinxiService.updateById(tuikuanxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        tuikuanxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
