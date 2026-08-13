package com.sist.web.service;

import java.util.List;

import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.sist.web.vo.RecipeDetailVO;
import com.sist.web.vo.RecipeVO;

/*
 *   user ====> DispatcherServlet
 *   					|
 *   			     Service
 *   					|
 *   				  Mapper
 *                      |
 *                    Oracle
 */
public interface RecipeService {
	public List<RecipeVO> recipeListData(int page);
	public int[] recipePages(int page);
	public int recipeTotalPage();
	public int recipeCount();
	public RecipeDetailVO recipeDetailData(int no);
}
