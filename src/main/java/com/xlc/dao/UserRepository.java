package com.xlc.dao;

import com.xlc.po.User;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Created by xlc on 2020/10/03
 */
public interface UserRepository extends JpaRepository<User,Long> {

    User findByUsernameAndPassword(String username, String password);
}
