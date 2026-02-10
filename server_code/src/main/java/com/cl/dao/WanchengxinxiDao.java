package com.cl.dao;

import com.cl.entity.WanchengxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.WanchengxinxiView;


/**
 * 完成信息
 * 
 * @author 
 * @email 
 * @date 2025-03-26 11:08:37
 */
public interface WanchengxinxiDao extends BaseMapper<WanchengxinxiEntity> {
	
	List<WanchengxinxiView> selectListView(@Param("ew") Wrapper<WanchengxinxiEntity> wrapper);

	List<WanchengxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<WanchengxinxiEntity> wrapper);
	
	WanchengxinxiView selectView(@Param("ew") Wrapper<WanchengxinxiEntity> wrapper);


}
