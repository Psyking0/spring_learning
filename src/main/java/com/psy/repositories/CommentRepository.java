package com.psy.repositories;

import com.psy.Comment;

public interface CommentRepository {
    void storeComment(Comment comment);
}