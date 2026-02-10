package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 预约信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-03-26 11:08:37
 */
@TableName("yuyuexinxi")
public class YuyuexinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public YuyuexinxiEntity() {
		
	}
	
	public YuyuexinxiEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 充电站编号
	 */
					
	private String chongdianzhanbianhao;
	
	/**
	 * 图片
	 */
					
	private String tupian;
	
	/**
	 * 小时价格
	 */
					
	private Double xiaoshijiage;
	
	/**
	 * 剩余电量
	 */
					
	private String shengyudianliang;
	
	/**
	 * 位置
	 */
					
	private String weizhi;
	
	/**
	 * 充电桩数量
	 */
					
	private String chongdianzhuangshuliang;
	
	/**
	 * 设备类型
	 */
					
	private String shebeileixing;
	
	/**
	 * 预约小时
	 */
					
	private Integer yuyuexiaoshi;
	
	/**
	 * 账号
	 */
					
	private String zhanghao;
	
	/**
	 * 总价
	 */
					
	private Double zongjia;
	
	/**
	 * 是否支付
	 */
					
	private String ispay;
	
	/**
	 * 是否审核
	 */
					
	private String sfsh;
	
	/**
	 * 回复内容
	 */
					
	private String shhf;
	
	/**
	 * 车辆名称
	 */
					
	private String cheliangmingcheng;
	

	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：充电站编号
	 */
	public void setChongdianzhanbianhao(String chongdianzhanbianhao) {
		this.chongdianzhanbianhao = chongdianzhanbianhao;
	}
	/**
	 * 获取：充电站编号
	 */
	public String getChongdianzhanbianhao() {
		return chongdianzhanbianhao;
	}
	/**
	 * 设置：图片
	 */
	public void setTupian(String tupian) {
		this.tupian = tupian;
	}
	/**
	 * 获取：图片
	 */
	public String getTupian() {
		return tupian;
	}
	/**
	 * 设置：小时价格
	 */
	public void setXiaoshijiage(Double xiaoshijiage) {
		this.xiaoshijiage = xiaoshijiage;
	}
	/**
	 * 获取：小时价格
	 */
	public Double getXiaoshijiage() {
		return xiaoshijiage;
	}
	/**
	 * 设置：剩余电量
	 */
	public void setShengyudianliang(String shengyudianliang) {
		this.shengyudianliang = shengyudianliang;
	}
	/**
	 * 获取：剩余电量
	 */
	public String getShengyudianliang() {
		return shengyudianliang;
	}
	/**
	 * 设置：位置
	 */
	public void setWeizhi(String weizhi) {
		this.weizhi = weizhi;
	}
	/**
	 * 获取：位置
	 */
	public String getWeizhi() {
		return weizhi;
	}
	/**
	 * 设置：充电桩数量
	 */
	public void setChongdianzhuangshuliang(String chongdianzhuangshuliang) {
		this.chongdianzhuangshuliang = chongdianzhuangshuliang;
	}
	/**
	 * 获取：充电桩数量
	 */
	public String getChongdianzhuangshuliang() {
		return chongdianzhuangshuliang;
	}
	/**
	 * 设置：设备类型
	 */
	public void setShebeileixing(String shebeileixing) {
		this.shebeileixing = shebeileixing;
	}
	/**
	 * 获取：设备类型
	 */
	public String getShebeileixing() {
		return shebeileixing;
	}
	/**
	 * 设置：预约小时
	 */
	public void setYuyuexiaoshi(Integer yuyuexiaoshi) {
		this.yuyuexiaoshi = yuyuexiaoshi;
	}
	/**
	 * 获取：预约小时
	 */
	public Integer getYuyuexiaoshi() {
		return yuyuexiaoshi;
	}
	/**
	 * 设置：账号
	 */
	public void setZhanghao(String zhanghao) {
		this.zhanghao = zhanghao;
	}
	/**
	 * 获取：账号
	 */
	public String getZhanghao() {
		return zhanghao;
	}
	/**
	 * 设置：总价
	 */
	public void setZongjia(Double zongjia) {
		this.zongjia = zongjia;
	}
	/**
	 * 获取：总价
	 */
	public Double getZongjia() {
		return zongjia;
	}
	/**
	 * 设置：是否支付
	 */
	public void setIspay(String ispay) {
		this.ispay = ispay;
	}
	/**
	 * 获取：是否支付
	 */
	public String getIspay() {
		return ispay;
	}
	/**
	 * 设置：是否审核
	 */
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
	/**
	 * 设置：回复内容
	 */
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	/**
	 * 获取：回复内容
	 */
	public String getShhf() {
		return shhf;
	}
	/**
	 * 设置：车辆名称
	 */
	public void setCheliangmingcheng(String cheliangmingcheng) {
		this.cheliangmingcheng = cheliangmingcheng;
	}
	/**
	 * 获取：车辆名称
	 */
	public String getCheliangmingcheng() {
		return cheliangmingcheng;
	}

}
