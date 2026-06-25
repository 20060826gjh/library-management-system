package com.library.controller;

import com.library.entity.Category;
import com.library.service.CategoryService;
import com.library.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 图书分类控制器
 */
@RestController
@RequestMapping("/api/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    /**
     * 根据ID查询分类
     */
    @GetMapping("/{id}")
    public Result<Category> getById(@PathVariable("id") Integer id) {
        Category category = categoryService.getById(id);
        if (category != null) {
            return Result.success(category);
        }
        return Result.error("分类不存在");
    }

    /**
     * 查询所有分类
     */
    @GetMapping("/list")
    public Result<List<Category>> list() {
        List<Category> list = categoryService.getAll();
        return Result.success(list);
    }

    /**
     * 根据父分类ID查询子分类
     */
    @GetMapping("/children/{parentId}")
    public Result<List<Category>> getByParentId(@PathVariable("parentId") Integer parentId) {
        List<Category> list = categoryService.getByParentId(parentId);
        return Result.success(list);
    }

    /**
     * 新增分类
     */
    @PostMapping("/add")
    public Result<String> add(@RequestBody Category category) {
        boolean result = categoryService.add(category);
        if (result) {
            return Result.success("添加成功");
        }
        return Result.error("添加失败");
    }

    /**
     * 更新分类
     */
    @PostMapping("/update")
    public Result<String> update(@RequestBody Category category) {
        boolean result = categoryService.update(category);
        if (result) {
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }

    /**
     * 删除分类
     */
    @PostMapping("/delete/{id}")
    public Result<String> delete(@PathVariable("id") Integer id) {
        boolean result = categoryService.delete(id);
        if (result) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}
