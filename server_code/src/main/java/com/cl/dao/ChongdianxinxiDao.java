package com.cl.dao;

import com.cl.entity.ChongdianxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChongdianxinxiView;


/**
 * 充电信息
 * 
 * @author 
 * @email 
 * @date 2025-03-26 11:08:37
 */
public interface ChongdianxinxiDao extends BaseMapper<ChongdianxinxiEntity> {
	
	List<ChongdianxinxiView> selectListView(@Param("ew") Wrapper<ChongdianxinxiEntity> wrapper);

	List<ChongdianxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<ChongdianxinxiEntity> wrapper);
	
	ChongdianxinxiView selectView(@Param("ew") Wrapper<ChongdianxinxiEntity> wrapper);


}
