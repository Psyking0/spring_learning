package com.psy;

import java.util.Arrays;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

// import com.psy.proxies.EmailCommentNotificationProxy;
// import com.psy.repositories.DBCommentRepository;
import com.psy.services.CommentService;

public class App 
{
    private static Logger logger = LoggerFactory.getLogger(App.class.getName());
    public static void main( String[] args ){
        var context  = new AnnotationConfigApplicationContext(ProjectConfiguration.class);
        // context.close();
        var commentService = context.getBean(CommentService.class);

        // var commentRepository = new DBCommentRepository();
        // var commentNotificationProxy = new EmailCommentNotificationProxy();
        // var commentService = new CommentService(commentRepository, commentNotificationProxy);
        var comment = new Comment();
        comment.setAuthor("koko");
        comment.setText("lolololol");
        System.out.println("HEllo");
        String value = commentService.publishComment(comment);
        commentService.deleteComment(comment);
        commentService.editComment(comment);
        logger.info(value);
    }
}

@Configuration
@ComponentScan(basePackages = {"com.psy"})
@EnableAspectJAutoProxy
class ProjectConfiguration {

    // @Bean
    // public LoggingAspect Aspect() {
    //     return new LoggingAspect();
    // }

}


@Aspect
@Component
@Order(1)
class LoggingAspect {
    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class.getName());

    @Around("@annotation(com.psy.services.ToLog)")
    public Object log(ProceedingJoinPoint joinPoint)throws Throwable{
        String methodname = joinPoint.getSignature().getName();
        Object [] args = joinPoint.getArgs();

        logger.info("Method "+ methodname + " with params " + Arrays.asList(args) +" will Exec");
        // Comment comment = new Comment();
        // comment.setAuthor("JOJO");
        // comment.setText("JOJO is great");
        // Object [] newArg = {comment}; 
        Object returnedByObject = joinPoint.proceed();

        logger.info("After Method Execution: " + returnedByObject );
        return returnedByObject;
    }   
}

@Aspect
@Component
@Order(2)
class SecurityAspect {
    private static final Logger logger = LoggerFactory.getLogger(SecurityAspect.class.getName());

    @Around(value = "@annotation(com.psy.services.ToLog)")
    public Object secure(ProceedingJoinPoint jointpoint) throws Throwable {
        logger.info("security Aspect: Calling the intercepted method");
        Object returnedValue = jointpoint.proceed();
        logger.info("Security Aspect: Method executed and returned "+ returnedValue);
        return returnedValue;
    }
}