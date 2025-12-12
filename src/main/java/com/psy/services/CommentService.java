package com.psy.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.psy.Comment;
import com.psy.proxies.CommentNotificatioProxy;
import com.psy.repositories.CommentRepository;

@Component
public class CommentService {
    private final CommentRepository commentRepository;
    private final CommentNotificatioProxy commentNotificatioProxy;

    public CommentService(CommentRepository commentRepository, CommentNotificatioProxy commentNotificatioProxy) {
        this.commentRepository = commentRepository;
        this.commentNotificatioProxy = commentNotificatioProxy;
    }
    public void publishComment(Comment comment){
        commentRepository.storeComment(comment);
        commentNotificatioProxy.sendComment(comment);
    }

}
