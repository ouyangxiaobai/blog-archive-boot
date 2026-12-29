package com.xlc.service;

import com.xlc.po.User;

/**
 * Created by xlc on 2020/10/15.
 */
public interface UserService {

    User checkUser(String username, String password);
}
