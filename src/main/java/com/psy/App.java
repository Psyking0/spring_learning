package com.psy;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

// import com.psy.proxies.EmailCommentNotificationProxy;
// import com.psy.repositories.DBCommentRepository;
import com.psy.services.CommentService;

public class App 
{
    public static void main( String[] args ){
        var context  = new AnnotationConfigApplicationContext(ProjectConfiguration.class);
        // context.close();

        // var commentRepository = new DBCommentRepository();
        // var commentNotificationProxy = new EmailCommentNotificationProxy();
        // var commentService = new CommentService(commentRepository, commentNotificationProxy);
        var comment = new Comment();
        comment.setAuthor("koko");
        comment.setText("lolololol");

        var commentService = context.getBean(CommentService.class);
        commentService.publishComment(comment);
    }
}

@Configuration
@ComponentScan(basePackages = {"com.psy.proxies", "com.psy.services", "com.psy.repositories"})
class ProjectConfiguration {
}
