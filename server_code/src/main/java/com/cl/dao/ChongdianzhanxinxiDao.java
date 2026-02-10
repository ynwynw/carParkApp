package com.cl.dao;

import com.cl.entity.ChongdianzhanxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChongdianzhanxinxiView;


/**
 * 充电站信息
 * 
 * @author 
 * @email 
 * @date 2025-03-26 11:08:37
 */
public interface ChongdianzhanxinxiDao extends BaseMapper<ChongdianzhanxinxiEntity> {
	
	List<ChongdianzhanxinxiView> selectListView(@Param("ew") Wrapper<ChongdianzhanxinxiEntity> wrapper);

	List<ChongdianzhanxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<ChongdianzhanxinxiEntity> wrapper);
	
	ChongdianzhanxinxiView selectView(@Param("ew") Wrapper<ChongdianzhanxinxiEntity> wrapper);


}
