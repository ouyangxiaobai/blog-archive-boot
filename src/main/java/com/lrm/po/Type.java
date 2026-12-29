package com.lrm.po;

import org.hibernate.validator.constraints.NotBlank;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by xlc on 2020/10/04.
 */
@Entity//表明是个实体类
@Table(name = "t_type") //表名
public class Type {

    @Id  //主键
    @GeneratedValue//主键生成策略
    private Long id;
    @NotBlank(message = "分类名称不能为空")
    private String name; //分类名称

    @OneToMany(mappedBy = "type")//一对多（单向），会产生中间表
    private List<Blog> blogs = new ArrayList<>();

    public Type() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Blog> getBlogs() {
        return blogs;
    }

    public void setBlogs(List<Blog> blogs) {
        this.blogs = blogs;
    }

    @Override
    public String toString() {
        return "Type{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
