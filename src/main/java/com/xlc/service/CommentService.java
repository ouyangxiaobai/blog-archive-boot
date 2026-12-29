package com.xlc.service;

import com.xlc.po.Comment;

import java.util.List;

/**
 * Created by xlc on 2020/10/22.
 */
public interface CommentService {

    List<Comment> listCommentByBlogId(Long blogId);

    Comment saveComment(Comment comment);

    void deleteCommentById(Long id);
}
