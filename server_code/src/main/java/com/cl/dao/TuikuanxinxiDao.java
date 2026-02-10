package com.cl.dao;

import com.cl.entity.TuikuanxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.TuikuanxinxiView;


/**
 * 退款信息
 * 
 * @author 
 * @email 
 * @date 2025-03-26 11:08:37
 */
public interface TuikuanxinxiDao extends BaseMapper<TuikuanxinxiEntity> {
	
	List<TuikuanxinxiView> selectListView(@Param("ew") Wrapper<TuikuanxinxiEntity> wrapper);

	List<TuikuanxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<TuikuanxinxiEntity> wrapper);
	
	TuikuanxinxiView selectView(@Param("ew") Wrapper<TuikuanxinxiEntity> wrapper);


}
