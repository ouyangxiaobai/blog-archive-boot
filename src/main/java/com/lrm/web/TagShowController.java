package com.lrm.web;

import com.lrm.po.Tag;
import com.lrm.service.BlogService;
import com.lrm.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

/**
 * Created by xlc on 2020/10/23.
 *
 * 前端标签
 */
@Controller
public class TagShowController {

    @Autowired
    private TagService tagService;

    @Autowired
    private BlogService blogService;

    /**
     *点击导航栏 标签 时，查询出所有标签,按标签下的博客数量降序排序，默认选中第一个标签(即博客数最多的那个标签)
     * 点击对应标签，展示该标签下的博客
     * */
    @GetMapping("/tags/{id}")
    public String tags(@PageableDefault(size = 8, sort = {"updateTime"}, direction = Sort.Direction.DESC) Pageable pageable,
                        @PathVariable Long id, Model model) {
        List<Tag> tags = tagService.listTagTop(10000);
        //当点击 标签时，id为-1，此时将第1个的标签值赋值给id变量
        if (id == -1) {
           id = tags.get(0).getId();
        }
        //标签信息
        model.addAttribute("tags", tags);
        model.addAttribute("page", blogService.listBlog(id,pageable));
        //当前选中的标签
        model.addAttribute("activeTagId", id);
        return "tags";
    }
}
