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

import com.cl.entity.ChongdianzhanxinxiEntity;
import com.cl.entity.view.ChongdianzhanxinxiView;

import com.cl.service.ChongdianzhanxinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 充电站信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-26 11:08:37
 */
@RestController
@RequestMapping("/chongdianzhanxinxi")
public class ChongdianzhanxinxiController {
    @Autowired
    private ChongdianzhanxinxiService chongdianzhanxinxiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChongdianzhanxinxiEntity chongdianzhanxinxi,
                                                                                                                                                                HttpServletRequest request){
                                    EntityWrapper<ChongdianzhanxinxiEntity> ew = new EntityWrapper<ChongdianzhanxinxiEntity>();
                                                                                                                                                                                                                                                    
        
        
        PageUtils page = chongdianzhanxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chongdianzhanxinxi), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ChongdianzhanxinxiEntity chongdianzhanxinxi,
		HttpServletRequest request){
        EntityWrapper<ChongdianzhanxinxiEntity> ew = new EntityWrapper<ChongdianzhanxinxiEntity>();

		PageUtils page = chongdianzhanxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chongdianzhanxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChongdianzhanxinxiEntity chongdianzhanxinxi){
       	EntityWrapper<ChongdianzhanxinxiEntity> ew = new EntityWrapper<ChongdianzhanxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( chongdianzhanxinxi, "chongdianzhanxinxi")); 
        return R.ok().put("data", chongdianzhanxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChongdianzhanxinxiEntity chongdianzhanxinxi){
        EntityWrapper< ChongdianzhanxinxiEntity> ew = new EntityWrapper< ChongdianzhanxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( chongdianzhanxinxi, "chongdianzhanxinxi")); 
		ChongdianzhanxinxiView chongdianzhanxinxiView =  chongdianzhanxinxiService.selectView(ew);
		return R.ok("查询充电站信息成功").put("data", chongdianzhanxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChongdianzhanxinxiEntity chongdianzhanxinxi = chongdianzhanxinxiService.selectById(id);
		chongdianzhanxinxi = chongdianzhanxinxiService.selectView(new EntityWrapper<ChongdianzhanxinxiEntity>().eq("id", id));
        return R.ok().put("data", chongdianzhanxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChongdianzhanxinxiEntity chongdianzhanxinxi = chongdianzhanxinxiService.selectById(id);
		chongdianzhanxinxi = chongdianzhanxinxiService.selectView(new EntityWrapper<ChongdianzhanxinxiEntity>().eq("id", id));
        return R.ok().put("data", chongdianzhanxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ChongdianzhanxinxiEntity chongdianzhanxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(chongdianzhanxinxi);
        chongdianzhanxinxiService.insert(chongdianzhanxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ChongdianzhanxinxiEntity chongdianzhanxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(chongdianzhanxinxi);
        chongdianzhanxinxiService.insert(chongdianzhanxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ChongdianzhanxinxiEntity chongdianzhanxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(chongdianzhanxinxi);
        chongdianzhanxinxiService.updateById(chongdianzhanxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        chongdianzhanxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
