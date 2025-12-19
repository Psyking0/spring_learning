package com.psy.services;

// import java.util.logging.Logger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;

import com.psy.Comment;
// import com.psy.proxies.CommentNotificatioProxy;
// import com.psy.repositories.CommentRepository;

@Service
public class CommentService {
    // private final CommentRepository commentRepository;
    // private final CommentNotificatioProxy commentNotificatioProxy;

    private final Logger logger = LoggerFactory.getLogger(CommentService.class.getName());

    public String publishComment(Comment comment){
        logger.info("Publishing info: " + comment.getText());
        return "Success";
    }

    // public CommentService(CommentRepository commentRepository, CommentNotificatioProxy commentNotificatioProxy) {
    //     this.commentRepository = commentRepository;
    //     this.commentNotificatioProxy = commentNotificatioProxy;
    // }

    // public void publishComment(Comment comment){
    //     commentRepository.storeComment(comment);
    //     commentNotificatioProxy.sendComment(comment);
    // }
}
