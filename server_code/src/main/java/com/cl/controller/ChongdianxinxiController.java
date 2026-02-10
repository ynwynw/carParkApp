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

import com.cl.entity.ChongdianxinxiEntity;
import com.cl.entity.view.ChongdianxinxiView;

import com.cl.service.ChongdianxinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 充电信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-26 11:08:37
 */
@RestController
@RequestMapping("/chongdianxinxi")
public class ChongdianxinxiController {
    @Autowired
    private ChongdianxinxiService chongdianxinxiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChongdianxinxiEntity chongdianxinxi,
                                                                                                                                                        HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                                                                            if(tableName.equals("yonghu")) {
                    chongdianxinxi.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                            EntityWrapper<ChongdianxinxiEntity> ew = new EntityWrapper<ChongdianxinxiEntity>();
                                                                                                                                                                                                                                            
        
        
        PageUtils page = chongdianxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chongdianxinxi), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ChongdianxinxiEntity chongdianxinxi,
		HttpServletRequest request){
        EntityWrapper<ChongdianxinxiEntity> ew = new EntityWrapper<ChongdianxinxiEntity>();

		PageUtils page = chongdianxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chongdianxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChongdianxinxiEntity chongdianxinxi){
       	EntityWrapper<ChongdianxinxiEntity> ew = new EntityWrapper<ChongdianxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( chongdianxinxi, "chongdianxinxi")); 
        return R.ok().put("data", chongdianxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChongdianxinxiEntity chongdianxinxi){
        EntityWrapper< ChongdianxinxiEntity> ew = new EntityWrapper< ChongdianxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( chongdianxinxi, "chongdianxinxi")); 
		ChongdianxinxiView chongdianxinxiView =  chongdianxinxiService.selectView(ew);
		return R.ok("查询充电信息成功").put("data", chongdianxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChongdianxinxiEntity chongdianxinxi = chongdianxinxiService.selectById(id);
		chongdianxinxi = chongdianxinxiService.selectView(new EntityWrapper<ChongdianxinxiEntity>().eq("id", id));
        return R.ok().put("data", chongdianxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChongdianxinxiEntity chongdianxinxi = chongdianxinxiService.selectById(id);
		chongdianxinxi = chongdianxinxiService.selectView(new EntityWrapper<ChongdianxinxiEntity>().eq("id", id));
        return R.ok().put("data", chongdianxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ChongdianxinxiEntity chongdianxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(chongdianxinxi);
        chongdianxinxiService.insert(chongdianxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ChongdianxinxiEntity chongdianxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(chongdianxinxi);
        chongdianxinxiService.insert(chongdianxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ChongdianxinxiEntity chongdianxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(chongdianxinxi);
        chongdianxinxiService.updateById(chongdianxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        chongdianxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
