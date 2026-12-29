package com.lrm.service;

import com.lrm.po.Type;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * Created by xlc on 2020/10/16.
 */
public interface TypeService {

    Type saveType(Type type);//保存type的实体对象

    Type getType(Long id);//根据id查询type

    Type getTypeByName(String name);

    Page<Type> listType(Pageable pageable);//分页查询

    List<Type> listType();

    List<Type> listTypeTop(Integer size);

    Type updateType(Long id,Type type);//先根据id查询到一个对象，在修改这个对象，在保存

    void deleteType(Long id);//根据id删除
}
