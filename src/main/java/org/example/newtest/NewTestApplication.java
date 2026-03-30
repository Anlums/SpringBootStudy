package org.example.newtest;

import org.example.newtest.controller.MyServlet;
import org.example.newtest.controller.MyFilter;
import org.example.newtest.controller.MyListener;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.boot.web.servlet.ServletListenerRegistrationBean;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@ServletComponentScan
public class NewTestApplication {
    public static void main(String[] args) {
        SpringApplication.run(NewTestApplication.class, args);
    }

//    //注册servlet
//    @Bean
//    public ServletRegistrationBean getServletRegistrationBean(){
//        ServletRegistrationBean bean = new ServletRegistrationBean(new MyServlet());
//        bean.addUrlMappings("/myServlet");
//        return bean;
//    }
//
//    //注册filter
//    @Bean
//    public FilterRegistrationBean getFilterRegistrationBean(){
//        FilterRegistrationBean bean = new FilterRegistrationBean(new MyFilter());
//        bean.addUrlPatterns("/*");
//        return bean;
//    }
//    //注册listener
//    @Bean
//    public ServletListenerRegistrationBean getServletListenerRegistrationBean(){
//        ServletListenerRegistrationBean bean = new ServletListenerRegistrationBean(new MyListener());
//        return bean;
//    }

}
