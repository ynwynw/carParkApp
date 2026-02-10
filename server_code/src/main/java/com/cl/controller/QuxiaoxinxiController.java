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

import com.cl.entity.QuxiaoxinxiEntity;
import com.cl.entity.view.QuxiaoxinxiView;

import com.cl.service.QuxiaoxinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 取消信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-26 11:08:37
 */
@RestController
@RequestMapping("/quxiaoxinxi")
public class QuxiaoxinxiController {
    @Autowired
    private QuxiaoxinxiService quxiaoxinxiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,QuxiaoxinxiEntity quxiaoxinxi,
                                                                                                                                                                    HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                                                                            if(tableName.equals("yonghu")) {
                    quxiaoxinxi.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                        EntityWrapper<QuxiaoxinxiEntity> ew = new EntityWrapper<QuxiaoxinxiEntity>();
                                                                                                                                                                                                                                                                
        
        
        PageUtils page = quxiaoxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, quxiaoxinxi), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,QuxiaoxinxiEntity quxiaoxinxi,
		HttpServletRequest request){
        EntityWrapper<QuxiaoxinxiEntity> ew = new EntityWrapper<QuxiaoxinxiEntity>();

		PageUtils page = quxiaoxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, quxiaoxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( QuxiaoxinxiEntity quxiaoxinxi){
       	EntityWrapper<QuxiaoxinxiEntity> ew = new EntityWrapper<QuxiaoxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( quxiaoxinxi, "quxiaoxinxi")); 
        return R.ok().put("data", quxiaoxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(QuxiaoxinxiEntity quxiaoxinxi){
        EntityWrapper< QuxiaoxinxiEntity> ew = new EntityWrapper< QuxiaoxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( quxiaoxinxi, "quxiaoxinxi")); 
		QuxiaoxinxiView quxiaoxinxiView =  quxiaoxinxiService.selectView(ew);
		return R.ok("查询取消信息成功").put("data", quxiaoxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        QuxiaoxinxiEntity quxiaoxinxi = quxiaoxinxiService.selectById(id);
		quxiaoxinxi = quxiaoxinxiService.selectView(new EntityWrapper<QuxiaoxinxiEntity>().eq("id", id));
        return R.ok().put("data", quxiaoxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        QuxiaoxinxiEntity quxiaoxinxi = quxiaoxinxiService.selectById(id);
		quxiaoxinxi = quxiaoxinxiService.selectView(new EntityWrapper<QuxiaoxinxiEntity>().eq("id", id));
        return R.ok().put("data", quxiaoxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody QuxiaoxinxiEntity quxiaoxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(quxiaoxinxi);
        quxiaoxinxiService.insert(quxiaoxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody QuxiaoxinxiEntity quxiaoxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(quxiaoxinxi);
        quxiaoxinxiService.insert(quxiaoxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody QuxiaoxinxiEntity quxiaoxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(quxiaoxinxi);
        quxiaoxinxiService.updateById(quxiaoxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        quxiaoxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
