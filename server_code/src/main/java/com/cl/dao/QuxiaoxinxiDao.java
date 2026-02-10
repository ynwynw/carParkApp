package com.cl.dao;

import com.cl.entity.QuxiaoxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.QuxiaoxinxiView;


/**
 * 取消信息
 * 
 * @author 
 * @email 
 * @date 2025-03-26 11:08:37
 */
public interface QuxiaoxinxiDao extends BaseMapper<QuxiaoxinxiEntity> {
	
	List<QuxiaoxinxiView> selectListView(@Param("ew") Wrapper<QuxiaoxinxiEntity> wrapper);

	List<QuxiaoxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<QuxiaoxinxiEntity> wrapper);
	
	QuxiaoxinxiView selectView(@Param("ew") Wrapper<QuxiaoxinxiEntity> wrapper);


}
