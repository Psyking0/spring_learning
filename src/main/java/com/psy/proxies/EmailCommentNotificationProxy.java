package com.psy.proxies;

import org.springframework.stereotype.Component;
import com.psy.Comment;

@Component
public class EmailCommentNotificationProxy implements CommentNotificatioProxy {
    @Override
    public void sendComment(Comment comment){
        System.out.println("Sending notification for comment: " + comment.getAuthor());
    }
}
