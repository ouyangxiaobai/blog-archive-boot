package com.lrm.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Created by xlc on 2020/10/24.
 *
 * 前端关于我
 */
@Controller
public class AboutShowController {

    /**
     * 点击导航栏的 "关于我"，跳转到about页面
     * */
    @GetMapping("/about")
    public String about() {
        return "about";
    }
}
