package com.sist.web.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;

import java.util.*;
import com.sist.web.vo.*;

@Mapper
@Repository
public interface RecipeMapper {
	/*
	<select id="recipeListData" resultType="com.sist.web.vo.RecipeVO"
		parameterType="int">
		SELECT no,poster,title,chef
		FROM recipe
		<include refid="where-no"/>
		OFFSET #{start} ROWS FETCH NEXT 12 ROWS ONLY 
	</select>
	*/
	public List<RecipeVO> recipeListData(int start);
	
	/*
	<!-- 총 개수 -->
	<select id="recipeCount" resultType="int">
		SELECT COUNT(*) FROM recipe
		<include refid="where-no"/>
	</select>
	 */
	public int recipeCount();
	
	// 상세보기(조회수 증가, 상세보기)
	// 1) 조회수 증가
	@Update("UPDATE recipe SET hit=hit+1 "
			+ "WHERE no=#{no}")
	public void recipeHitIncrement(int no);
	
	// 2) 상세보기
	@Select("SELECT * FROM recipedetail "
			+ "WHERE no=#{no}")
	public RecipeDetailVO recipeDetailData(int no);
}
