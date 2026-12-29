package com.lrm.service;

import com.lrm.po.User;

/**
 * Created by xlc on 2020/10/15.
 */
public interface UserService {

    User checkUser(String username, String password);//根据用户名和密码检查
}
