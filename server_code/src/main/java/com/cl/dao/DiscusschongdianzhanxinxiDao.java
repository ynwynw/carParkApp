package com.cl.dao;

import com.cl.entity.DiscusschongdianzhanxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscusschongdianzhanxinxiView;


/**
 * 充电站信息评论表
 * 
 * @author 
 * @email 
 * @date 2025-03-26 11:08:37
 */
public interface DiscusschongdianzhanxinxiDao extends BaseMapper<DiscusschongdianzhanxinxiEntity> {
	
	List<DiscusschongdianzhanxinxiView> selectListView(@Param("ew") Wrapper<DiscusschongdianzhanxinxiEntity> wrapper);

	List<DiscusschongdianzhanxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<DiscusschongdianzhanxinxiEntity> wrapper);
	
	DiscusschongdianzhanxinxiView selectView(@Param("ew") Wrapper<DiscusschongdianzhanxinxiEntity> wrapper);


}
